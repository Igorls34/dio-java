package aula3;

import java.util.Scanner;

public class Exercicio2Aula3 {

    /*
     * =========================================================================
     * EXERCÍCIO 2 - CONTROLE DE FUNÇÕES DE UM CARRO
     * =========================================================================
     * Regras:
     * 1. Criado desligado, em ponto morto (marcha 0) e velocidade 0.
     * 2. Desligado não realiza nenhuma função (exceto ligar).
     * 3. Acelerar: +1 km/h (máx 120 km/h).
     * 4. Diminuir: -1 km/h (mín 0 km/h).
     * 5. Possui 6 marchas (0 a 6). Não pode pular marcha (subir/descer 1 por 1).
     * 6. Limites de velocidade por marcha:
     *    - Marcha 0 (Ponto Morto): não pode acelerar (velocidade 0)
     *    - 1ª marcha: 0 km/h a 20 km/h
     *    - 2ª marcha: 21 km/h a 40 km/h
     *    - 3ª marcha: 41 km/h a 60 km/h
     *    - 4ª marcha: 61 km/h a 80 km/h
     *    - 5ª marcha: 81 km/h a 100 km/h
     *    - 6ª marcha: 101 km/h a 120 km/h
     * 7. Desligar: apenas se estiver em ponto morto (0) e velocidade 0 km/h.
     * 8. Virar esquerda/direita: apenas entre 1 km/h e 40 km/h.
     */

    private boolean ligado;
    private int velocidade;
    private int marcha; // 0 = ponto morto, 1 a 6 = marchas

    // Construtor: inicializa desligado, ponto morto e velocidade 0
    public Exercicio2Aula3() {
        this.ligado = false;
        this.velocidade = 0;
        this.marcha = 0;
    }

    // 1. Ligar o carro
    public void ligar() {
        if (this.ligado) {
            System.out.println("[Aviso] O carro já está ligado!");
            return;
        }
        this.ligado = true;
        System.out.println("-> O carro foi LIGADO com sucesso. (Ponto Morto / 0 km/h)");
    }

    // 2. Desligar o carro
    public void desligar() {
        if (!validarCarroLigado()) return;

        // Regra: "O carro poderá ser desligado se estiver em ponto morto (marcha 0) e sua velocidade em 0 km"
        if (this.marcha != 0 || this.velocidade != 0) {
            System.out.println("[Erro] O carro só pode ser desligado se estiver parado (0 km/h) e em ponto morto (marcha 0)!");
            System.out.printf("Estado atual: Velocidade = %d km/h, Marcha = %d%n", this.velocidade, this.marcha);
            return;
        }

        this.ligado = false;
        System.out.println("-> O carro foi DESLIGADO com sucesso.");
    }

    // 3. Acelerar
    public void acelerar() {
        if (!validarCarroLigado()) return;

        // Regra: "se o carro estiver na marcha 0 (ponto morto) ele não pode acelerar"
        if (this.marcha == 0) {
            System.out.println("[Aviso] O carro está em Ponto Morto (Marcha 0). Engate a 1ª marcha para acelerar!");
            return;
        }

        // Limite máximo geral do carro
        if (this.velocidade >= 120) {
            System.out.println("[Aviso] Velocidade máxima do carro (120 km/h) já atingida!");
            return;
        }

        int limiteMaximoMarcha = getVelocidadeMaximaMarcha(this.marcha);

        // Regra: velocidade deve respeitar o limite máximo da marcha atual
        if (this.velocidade + 1 > limiteMaximoMarcha) {
            System.out.printf("[Aviso] Limite máximo da %dª marcha (%d km/h) atingido! Suba a marcha para continuar acelerando.%n",
                    this.marcha, limiteMaximoMarcha);
            return;
        }

        this.velocidade++;
        System.out.printf("-> Acelerou: %d km/h (Marcha %d)%n", this.velocidade, this.marcha);
    }

    // 4. Diminuir velocidade
    public void diminuirVelocidade() {
        if (!validarCarroLigado()) return;

        if (this.velocidade <= 0) {
            System.out.println("[Aviso] O carro já está completamente parado (0 km/h).");
            return;
        }

        int limiteMinimoMarcha = getVelocidadeMinimaMarcha(this.marcha);

        // Regra: velocidade deve respeitar o limite mínimo da marcha atual
        if (this.velocidade - 1 < limiteMinimoMarcha) {
            System.out.printf("[Aviso] Limite mínimo da %dª marcha (%d km/h) atingido! Reduza a marcha para diminuir mais a velocidade.%n",
                    this.marcha, limiteMinimoMarcha);
            return;
        }

        this.velocidade--;
        System.out.printf("-> Diminuiu velocidade: %d km/h (Marcha %d)%n", this.velocidade, this.marcha);
    }

    // 5. Virar para esquerda ou direita
    public void virar(String direcao) {
        if (!validarCarroLigado()) return;

        // Regra: "O carro só pode virar para esquerda/direita se sua velocidade for de no mínimo 1km e no máximo 40km"
        if (this.velocidade < 1) {
            System.out.println("[Erro] O carro não pode virar parado! A velocidade mínima para manobrar é de 1 km/h.");
            return;
        }

        if (this.velocidade > 40) {
            System.out.printf("[Perigo] Velocidade muito alta (%d km/h) para virar! O limite seguro para curvas é 40 km/h.%n", this.velocidade);
            return;
        }

        System.out.printf("-> Carro virou para a %s com segurança a %d km/h.%n", direcao.toUpperCase(), this.velocidade);
    }

    // 6. Verificar velocidade e estado
    public void verificarVelocidade() {
        System.out.println("----- STATUS DO CARRO -----");
        System.out.println("Estado:     " + (this.ligado ? "LIGADO" : "DESLIGADO"));
        System.out.println("Marcha:     " + (this.marcha == 0 ? "Ponto Morto (0)" : this.marcha + "ª Marcha"));
        System.out.println("Velocidade: " + this.velocidade + " km/h");
        System.out.println("---------------------------");
    }

    // 7. Trocar a marcha
    public void trocarMarcha(int novaMarcha) {
        if (!validarCarroLigado()) return;

        if (novaMarcha < 0 || novaMarcha > 6) {
            System.out.println("[Erro] Marcha inválida! O carro possui marchas de 0 a 6.");
            return;
        }

        if (novaMarcha == this.marcha) {
            System.out.println("[Aviso] O carro já está nessa marcha!");
            return;
        }

        // Regra: "não deve ser permitido pular uma marcha no carro"
        if (Math.abs(novaMarcha - this.marcha) != 1) {
            System.out.printf("[Erro] Não é permitido pular marchas! Marcha atual: %d. Você só pode mudar para %d ou %d.%n",
                    this.marcha, this.marcha - 1, this.marcha + 1);
            return;
        }

        // Validar compatibilidade da velocidade atual com a nova marcha
        int vMin = getVelocidadeMinimaMarcha(novaMarcha);
        int vMax = getVelocidadeMaximaMarcha(novaMarcha);

        // Permitir troca se a velocidade estiver dentro do intervalo ou na transição exata
        boolean compativel = (this.velocidade >= vMin && this.velocidade <= vMax)
                || (novaMarcha > this.marcha && this.velocidade == getVelocidadeMaximaMarcha(this.marcha))
                || (novaMarcha < this.marcha && this.velocidade == getVelocidadeMinimaMarcha(this.marcha));

        if (!compativel) {
            System.out.printf("[Erro] Velocidade atual (%d km/h) incompatível com a marcha %d (faixa permitida: %d km/h a %d km/h)!%n",
                    this.velocidade, novaMarcha, vMin, vMax);
            return;
        }

        int marchaAnterior = this.marcha;
        this.marcha = novaMarcha;
        System.out.printf("-> Marcha trocada com sucesso: de %d para %d!%n", marchaAnterior, this.marcha);
    }

    // Validador da regra: "O carro desligado não pode realizar nenhuma função"
    private boolean validarCarroLigado() {
        if (!this.ligado) {
            System.out.println("[Erro] O carro está DESLIGADO! Ligue o carro antes de realizar qualquer ação.");
            return false;
        }
        return true;
    }

    // Faixas de velocidade permitidas por marcha
    private int getVelocidadeMinimaMarcha(int m) {
        switch (m) {
            case 1: return 0;
            case 2: return 21;
            case 3: return 41;
            case 4: return 61;
            case 5: return 81;
            case 6: return 101;
            default: return 0; // Ponto Morto
        }
    }

    private int getVelocidadeMaximaMarcha(int m) {
        switch (m) {
            case 1: return 20;
            case 2: return 40;
            case 3: return 60;
            case 4: return 80;
            case 5: return 100;
            case 6: return 120;
            default: return 0; // Ponto Morto não pode acelerar
        }
    }

    // =========================================================================
    // MÉTODO MAIN - INTERFACE INTERATIVA PARA DIRIGIR O CARRO
    // =========================================================================
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Exercicio2Aula3 carro = new Exercicio2Aula3();

        System.out.println("==================================================");
        System.out.println("          SIMULADOR DE CARRO - AULA 3             ");
        System.out.println("==================================================");

        int opcao = -1;
        do {
            System.out.println("\n--------------------------------------------------");
            System.out.println("               PAINEL DO CARRO                    ");
            System.out.println("--------------------------------------------------");
            System.out.println("1 - Ligar o carro");
            System.out.println("2 - Desligar o carro");
            System.out.println("3 - Acelerar (+1 km/h)");
            System.out.println("4 - Diminuir velocidade (-1 km/h)");
            System.out.println("5 - Subir marcha (+1)");
            System.out.println("6 - Reduzir marcha (-1)");
            System.out.println("7 - Virar para a Esquerda");
            System.out.println("8 - Virar para a Direita");
            System.out.println("9 - Verificar Velocidade e Status");
            System.out.println("0 - Sair do simulador");
            System.out.print("Escolha uma ação: ");

            if (!scanner.hasNextInt()) {
                System.out.println("[Erro] Digite uma opção numérica válida!");
                scanner.nextLine();
                continue;
            }

            opcao = scanner.nextInt();
            System.out.println();

            switch (opcao) {
                case 1:
                    carro.ligar();
                    break;
                case 2:
                    carro.desligar();
                    break;
                case 3:
                    carro.acelerar();
                    break;
                case 4:
                    carro.diminuirVelocidade();
                    break;
                case 5:
                    carro.trocarMarcha(carro.marcha + 1);
                    break;
                case 6:
                    carro.trocarMarcha(carro.marcha - 1);
                    break;
                case 7:
                    carro.virar("esquerda");
                    break;
                case 8:
                    carro.virar("direita");
                    break;
                case 9:
                    carro.verificarVelocidade();
                    break;
                case 0:
                    System.out.println("Saindo do simulador de carro...");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 0);
    }
}

