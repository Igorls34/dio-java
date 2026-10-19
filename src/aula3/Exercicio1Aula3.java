package aula3;

import java.util.Scanner;

public class Exercicio1Aula3 {

    /*
     * =========================================================================
     * EXERCÍCIO 1 - CONTA BANCÁRIA COM CHEQUE ESPECIAL
     * =========================================================================
     * Regras:
     * 1. Limite de cheque especial somado ao saldo da conta.
     * 2. Valor do cheque especial definido no momento da criação:
     *    - Depósito inicial <= R$ 500,00 -> Cheque especial de R$ 50,00.
     *    - Depósito inicial > R$ 500,00  -> Cheque especial de 50% do depósito.
     * 3. Se usar o cheque especial, cobra taxa de 20% sobre o valor usado
     *    assim que houver saldo/depósito disponível.
     * Operações:
     * - Consultar saldo
     * - Consultar cheque especial
     * - Depositar dinheiro
     * - Sacar dinheiro
     * - Pagar boleto
     * - Verificar se está usando cheque especial
     */

    // Atributos da Conta
    private double saldo;
    private double limiteChequeEspecial;
    private double chequeEspecialUsado;
    private double taxaPendenteChequeEspecial;

    // Construtor: inicializa a conta com o depósito inicial e calcula o cheque especial
    public Exercicio1Aula3(double depositoInicial) {
        if (depositoInicial < 0) {
            depositoInicial = 0;
        }
        this.saldo = depositoInicial;

        // Regra do valor do cheque especial
        if (depositoInicial <= 500.0) {
            this.limiteChequeEspecial = 50.0;
        } else {
            this.limiteChequeEspecial = depositoInicial * 0.50; // 50% do valor depositado
        }

        this.chequeEspecialUsado = 0.0;
        this.taxaPendenteChequeEspecial = 0.0;
    }

    // 1. Consultar saldo (apenas o saldo próprio da conta)
    public double getSaldo() {
        return this.saldo;
    }

    // Limite total do cheque especial contratado
    public double getLimiteChequeEspecial() {
        return this.limiteChequeEspecial;
    }

    // Limite de cheque especial que ainda está disponível para uso
    public double getChequeEspecialDisponivel() {
        return this.limiteChequeEspecial - this.chequeEspecialUsado;
    }

    // Saldo total disponível para gastos (saldo próprio + cheque especial disponível)
    public double getSaldoTotalComChequeEspecial() {
        return this.saldo + getChequeEspecialDisponivel();
    }

    // 2. Consultar detalhes do cheque especial
    public void consultarChequeEspecial() {
        System.out.println("----- DETALHES DO CHEQUE ESPECIAL -----");
        System.out.printf("Limite Total Contratado: R$ %.2f%n", this.limiteChequeEspecial);
        System.out.printf("Limite Utilizado:        R$ %.2f%n", this.chequeEspecialUsado);
        System.out.printf("Limite Disponível:       R$ %.2f%n", getChequeEspecialDisponivel());
        System.out.printf("Taxa Pendente (20%%):     R$ %.2f%n", this.taxaPendenteChequeEspecial);
        System.out.println("Está usando cheque esp.? " + (estaUsandoChequeEspecial() ? "SIM" : "NÃO"));
        System.out.println("---------------------------------------");
    }

    // 6. Verificar se a conta está usando cheque especial
    public boolean estaUsandoChequeEspecial() {
        return this.chequeEspecialUsado > 0;
    }

    // 3. Depositar dinheiro
    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("[Erro] O valor do depósito deve ser maior que zero!");
            return;
        }

        System.out.printf("Depósito de R$ %.2f realizado com sucesso.%n", valor);

        // Regra: "assim que possível a conta deve cobrar uma taxa de 20% do valor usado"
        // 1º passo: cobrar taxa pendente se houver
        if (this.taxaPendenteChequeEspecial > 0) {
            if (valor >= this.taxaPendenteChequeEspecial) {
                valor -= this.taxaPendenteChequeEspecial;
                System.out.printf("-> Taxa de R$ %.2f do cheque especial cobrada.%n", this.taxaPendenteChequeEspecial);
                this.taxaPendenteChequeEspecial = 0;
            } else {
                this.taxaPendenteChequeEspecial -= valor;
                System.out.printf("-> R$ %.2f abatido da taxa do cheque especial. Restam R$ %.2f pendentes.%n", valor, this.taxaPendenteChequeEspecial);
                valor = 0;
            }
        }

        // 2º passo: cobrir o cheque especial usado
        if (valor > 0 && this.chequeEspecialUsado > 0) {
            if (valor >= this.chequeEspecialUsado) {
                valor -= this.chequeEspecialUsado;
                System.out.printf("-> Cheque especial de R$ %.2f quitado com sucesso.%n", this.chequeEspecialUsado);
                this.chequeEspecialUsado = 0;
            } else {
                this.chequeEspecialUsado -= valor;
                System.out.printf("-> R$ %.2f usado para amortizar cheque especial. Restam R$ %.2f em aberto.%n", valor, this.chequeEspecialUsado);
                valor = 0;
            }
        }

        // 3º passo: o que sobrar vai para o saldo positivo da conta
        if (valor > 0) {
            this.saldo += valor;
        }
    }

    // Método auxiliar compartilhado para debitar valores (saque ou boleto)
    private boolean debitar(double valor, String operacao) {
        if (valor <= 0) {
            System.out.println("[Erro] O valor da operação deve ser maior que zero!");
            return false;
        }

        double totalDisponivel = getSaldoTotalComChequeEspecial();
        if (valor > totalDisponivel) {
            System.out.printf("[Erro] Saldo insuficiente! Disponível: R$ %.2f (Saldo: R$ %.2f + Cheque: R$ %.2f)%n",
                    totalDisponivel, this.saldo, getChequeEspecialDisponivel());
            return false;
        }

        // Caso 1: O saldo próprio cobre todo o valor
        if (valor <= this.saldo) {
            this.saldo -= valor;
            System.out.printf("%s de R$ %.2f realizado(a) com sucesso debitado do saldo próprio.%n", operacao, valor);
            return true;
        }

        // Caso 2: Precisa acionar o cheque especial
        double restante = valor - this.saldo;
        this.saldo = 0; // zera o saldo próprio
        this.chequeEspecialUsado += restante;

        // Regra: taxa de 20% sobre o novo valor usado do cheque especial
        double taxa = restante * 0.20;
        this.taxaPendenteChequeEspecial += taxa;

        System.out.printf("%s de R$ %.2f realizado(a) com sucesso!%n", operacao, valor);
        System.out.printf("-> Cheque especial utilizado: R$ %.2f.%n", restante);
        System.out.printf("-> Taxa de 20%% gerada: R$ %.2f (será cobrada no próximo depósito).%n", taxa);
        return true;
    }

    // 4. Sacar dinheiro
    public boolean sacar(double valor) {
        return debitar(valor, "Saque");
    }

    // 5. Pagar um boleto
    public boolean pagarBoleto(double valor) {
        return debitar(valor, "Pagamento de boleto");
    }

    // =========================================================================
    // MÉTODO MAIN - INTERFACE INTERATIVA PARA TESTAR A CONTA
    // =========================================================================
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("==================================================");
        System.out.println("      CRIAÇÃO DE CONTA BANCÁRIA - AULA 3          ");
        System.out.println("==================================================");
        System.out.print("Informe o valor do depósito inicial: R$ ");
        double depositoInicial = scanner.nextDouble();

        Exercicio1Aula3 conta = new Exercicio1Aula3(depositoInicial);

        System.out.println("\nConta criada com sucesso!");
        System.out.printf("Saldo inicial: R$ %.2f | Limite de Cheque Especial: R$ %.2f%n",
                conta.getSaldo(), conta.getLimiteChequeEspecial());

        int opcao = -1;
        do {
            System.out.println("\n--------------------------------------------------");
            System.out.println("               MENU OPERAÇÕES                     ");
            System.out.println("--------------------------------------------------");
            System.out.println("1 - Consultar Saldo");
            System.out.println("2 - Consultar Cheque Especial");
            System.out.println("3 - Depositar Dinheiro");
            System.out.println("4 - Sacar Dinheiro");
            System.out.println("5 - Pagar Boleto");
            System.out.println("6 - Verificar se está usando Cheque Especial");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma operação: ");

            if (!scanner.hasNextInt()) {
                System.out.println("[Erro] Digite uma opção numérica válida!");
                scanner.nextLine();
                continue;
            }

            opcao = scanner.nextInt();
            System.out.println();

            switch (opcao) {
                case 1:
                    System.out.printf("Saldo próprio: R$ %.2f%n", conta.getSaldo());
                    System.out.printf("Saldo total disponível (com cheque especial): R$ %.2f%n",
                            conta.getSaldoTotalComChequeEspecial());
                    break;

                case 2:
                    conta.consultarChequeEspecial();
                    break;

                case 3:
                    System.out.print("Digite o valor para depósito: R$ ");
                    double vDep = scanner.nextDouble();
                    conta.depositar(vDep);
                    break;

                case 4:
                    System.out.print("Digite o valor para saque: R$ ");
                    double vSaque = scanner.nextDouble();
                    conta.sacar(vSaque);
                    break;

                case 5:
                    System.out.print("Digite o valor do boleto a pagar: R$ ");
                    double vBoleto = scanner.nextDouble();
                    conta.pagarBoleto(vBoleto);
                    break;

                case 6:
                    if (conta.estaUsandoChequeEspecial()) {
                        System.out.println("Atenção: A conta ESTÁ utilizando o limite do cheque especial!");
                    } else {
                        System.out.println("A conta NÃO está utilizando o cheque especial.");
                    }
                    break;

                case 0:
                    System.out.println("Saindo da conta bancária...");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 0);
    }
}

