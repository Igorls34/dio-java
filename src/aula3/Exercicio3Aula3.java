package aula3;

import java.util.Scanner;

public class Exercicio3Aula3 {

    /*
     * =========================================================================
     * EXERCÍCIO 3 - CONTROLE DE MÁQUINA DE BANHO DE PET SHOP
     * =========================================================================
     * Regras:
     * 1. A máquina permite somente 1 pet por vez.
     * 2. Capacidade máxima: 30 litros de água e 10 litros de shampoo.
     * 3. Abastecimento: adiciona 2 litros por vez (água ou shampoo).
     * 4. Cada banho consome: 10 litros de água e 2 litros de shampoo.
     * 5. Se o pet for retirado da máquina SEM estar limpo, a máquina fica
     *    suja e é OBRIGATÓRIO limpá-la antes de receber outro pet.
     * 6. Limpeza da máquina consome: 3 litros de água e 1 litro de shampoo.
     * Operações:
     * - Dar banho no pet;
     * - Abastecer com água;
     * - Abastecer com shampoo;
     * - Verificar nível de água;
     * - Verificar nível de shampoo;
     * - Verificar se tem pet no banho;
     * - Colocar pet na máquina;
     * - Retirar pet da máquina;
     * - Limpar máquina.
     */

    private int nivelAgua;          // máximo 30 litros
    private int nivelShampoo;       // máximo 10 litros
    private boolean temPet;         // se há pet na máquina (máx 1)
    private boolean petLimpo;       // se o pet atual já tomou banho
    private boolean maquinaLimpa;   // se a máquina está limpa para uso

    public Exercicio3Aula3() {
        this.nivelAgua = 0;
        this.nivelShampoo = 0;
        this.temPet = false;
        this.petLimpo = false;
        this.maquinaLimpa = true; // Máquina nova começa limpa
    }

    // 1. Colocar pet na máquina
    public void colocarPet() {
        // Regra: "A máquina de banho deve permitir somente 1 pet por vez"
        if (this.temPet) {
            System.out.println("[Erro] Já existe um pet dentro da máquina! Retire-o antes de colocar outro.");
            return;
        }

        // Regra: "Se o pet for retirado sem estar limpo será necessário limpar a máquina para permitir outro pet"
        if (!this.maquinaLimpa) {
            System.out.println("[Erro] A máquina está SUJA porque o último pet saiu sem tomar banho!");
            System.out.println("-> Realize a limpeza da máquina antes de colocar um novo pet.");
            return;
        }

        this.temPet = true;
        this.petLimpo = false;
        System.out.println("-> Pet colocado na máquina com sucesso. Pronto para o banho!");
    }

    // 2. Dar banho no pet
    public void darBanho() {
        if (!this.temPet) {
            System.out.println("[Aviso] Não há nenhum pet na máquina para dar banho!");
            return;
        }

        if (this.petLimpo) {
            System.out.println("[Aviso] Este pet já tomou banho e está limpo e cheiroso!");
            return;
        }

        // Regra: "Cada banho realizado irá consumir 10 litros de água e 2 litros de shampoo"
        if (this.nivelAgua < 10) {
            System.out.printf("[Erro] Água insuficiente para o banho! Nível atual: %dL (necessário: 10L). Abasteça a água.%n", this.nivelAgua);
            return;
        }

        if (this.nivelShampoo < 2) {
            System.out.printf("[Erro] Shampoo insuficiente para o banho! Nível atual: %dL (necessário: 2L). Abasteça o shampoo.%n", this.nivelShampoo);
            return;
        }

        this.nivelAgua -= 10;
        this.nivelShampoo -= 2;
        this.petLimpo = true;

        System.out.println("-> Banho realizado com sucesso! O pet está limpo!");
        System.out.printf("-> Consumidos: 10L de água e 2L de shampoo. (Restam: %dL água | %dL shampoo)%n",
                this.nivelAgua, this.nivelShampoo);
    }

    // 3. Retirar pet da máquina
    public void retirarPet() {
        if (!this.temPet) {
            System.out.println("[Aviso] Não há nenhum pet na máquina para retirar.");
            return;
        }

        // Regra: "Se o pet for retirado da máquina sem estar limpo será necessário limpar a máquina"
        if (!this.petLimpo) {
            this.maquinaLimpa = false;
            System.out.println("[Atenção] O pet foi retirado SEM TOMAR BANHO!");
            System.out.println("-> A máquina ficou contaminada/suja e precisará ser limpa antes do próximo pet.");
        } else {
            System.out.println("-> Pet limpo e cheiroso entregue ao tutor com sucesso!");
        }

        this.temPet = false;
        this.petLimpo = false;
    }

    // 4. Limpar máquina
    public void limparMaquina() {
        if (this.temPet) {
            System.out.println("[Perigo] Não é possível limpar a máquina com um pet dentro dela! Retire o pet primeiro.");
            return;
        }

        if (this.maquinaLimpa) {
            System.out.println("[Aviso] A máquina já está limpa e higienizada.");
            return;
        }

        // Regra: "A limpeza da máquina irá consumir 3 litros de água e 1 litro de shampoo"
        if (this.nivelAgua < 3) {
            System.out.printf("[Erro] Água insuficiente para limpeza! Nível atual: %dL (necessário: 3L).%n", this.nivelAgua);
            return;
        }

        if (this.nivelShampoo < 1) {
            System.out.printf("[Erro] Shampoo insuficiente para limpeza! Nível atual: %dL (necessário: 1L).%n", this.nivelShampoo);
            return;
        }

        this.nivelAgua -= 3;
        this.nivelShampoo -= 1;
        this.maquinaLimpa = true;

        System.out.println("-> Máquina limpa e higienizada com sucesso!");
        System.out.printf("-> Consumo da limpeza: 3L de água e 1L de shampoo. (Restam: %dL água | %dL shampoo)%n",
                this.nivelAgua, this.nivelShampoo);
    }

    // 5. Abastecer com água
    public void abastecerAgua() {
        // Regra: "A máquina tem capacidade máxima de 30 litros de água"
        // Regra: "O abastecimento deve permitir 2 litros por vez que for acionado"
        if (this.nivelAgua >= 30) {
            System.out.println("[Aviso] O tanque de água já está cheio (30 litros)!");
            return;
        }

        int incremento = Math.min(2, 30 - this.nivelAgua);
        this.nivelAgua += incremento;
        System.out.printf("-> Abastecido com %d litro(s) de água. Nível atual: %d/30 L%n", incremento, this.nivelAgua);
    }

    // 6. Abastecer com shampoo
    public void abastecerShampoo() {
        // Regra: "A máquina tem capacidade máxima de 10 litros de shampoo"
        // Regra: "O abastecimento deve permitir 2 litros por vez que for acionado"
        if (this.nivelShampoo >= 10) {
            System.out.println("[Aviso] O tanque de shampoo já está cheio (10 litros)!");
            return;
        }

        int incremento = Math.min(2, 10 - this.nivelShampoo);
        this.nivelShampoo += incremento;
        System.out.printf("-> Abastecido com %d litro(s) de shampoo. Nível atual: %d/10 L%n", incremento, this.nivelShampoo);
    }

    // 7. Verificar nível de água
    public void verificarNivelAgua() {
        System.out.printf("Nível de Água: %d / 30 litros.%n", this.nivelAgua);
    }

    // 8. Verificar nível de shampoo
    public void verificarNivelShampoo() {
        System.out.printf("Nível de Shampoo: %d / 10 litros.%n", this.nivelShampoo);
    }

    // 9. Verificar se tem pet no banho
    public void verificarSeTemPet() {
        if (this.temPet) {
            System.out.println("Situação: Há 1 pet na máquina. Status: " + (this.petLimpo ? "BANHO TOMADO (LIMPO)" : "AGUARDANDO BANHO (SUJO)"));
        } else {
            System.out.println("Situação: Máquina vazia (nenhum pet no momento).");
        }
        System.out.println("Condição da Máquina: " + (this.maquinaLimpa ? "LIMPA E PRONTA" : "SUJA (NECESSITA LIMPEZA)"));
    }

    // =========================================================================
    // MÉTODO MAIN - INTERFACE INTERATIVA PARA TESTAR A MÁQUINA DE PET SHOP
    // =========================================================================
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Exercicio3Aula3 petshop = new Exercicio3Aula3();

        System.out.println("==================================================");
        System.out.println("       MÁQUINA DE BANHO PET SHOP - AULA 3         ");
        System.out.println("==================================================");

        int opcao = -1;
        do {
            System.out.println("\n--------------------------------------------------");
            System.out.println("               PAINEL DA MÁQUINA                  ");
            System.out.println("--------------------------------------------------");
            System.out.println("1 - Colocar pet na máquina");
            System.out.println("2 - Dar banho no pet");
            System.out.println("3 - Retirar pet da máquina");
            System.out.println("4 - Limpar máquina");
            System.out.println("5 - Abastecer com água (+2L)");
            System.out.println("6 - Abastecer com shampoo (+2L)");
            System.out.println("7 - Verificar nível de água");
            System.out.println("8 - Verificar nível de shampoo");
            System.out.println("9 - Verificar status geral e se tem pet");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            if (!scanner.hasNextInt()) {
                System.out.println("[Erro] Digite uma opção numérica válida!");
                scanner.nextLine();
                continue;
            }

            opcao = scanner.nextInt();
            System.out.println();

            switch (opcao) {
                case 1:
                    petshop.colocarPet();
                    break;
                case 2:
                    petshop.darBanho();
                    break;
                case 3:
                    petshop.retirarPet();
                    break;
                case 4:
                    petshop.limparMaquina();
                    break;
                case 5:
                    petshop.abastecerAgua();
                    break;
                case 6:
                    petshop.abastecerShampoo();
                    break;
                case 7:
                    petshop.verificarNivelAgua();
                    break;
                case 8:
                    petshop.verificarNivelShampoo();
                    break;
                case 9:
                    petshop.verificarSeTemPet();
                    break;
                case 0:
                    System.out.println("Saindo do painel da máquina de banho...");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 0);
    }
}

