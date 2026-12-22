package aula4.exercicio1;

public class Exercicio1Aula4 {

    public static void main(String[] args) {
        Ingresso ingresso = new Ingresso("Filme de exemplo", 40.00, true);
        Ingresso meiaEntrada = new IngressoMeiaEntrada("Filme de exemplo", 40.00, true);
        Ingresso ingressoFamilia = new IngressoFamilia("Filme de exemplo", 40.00, false, 4);

        exibirIngresso("Inteira", ingresso);
        exibirIngresso("Meia entrada", meiaEntrada);
        exibirIngresso("Família (4 pessoas)", ingressoFamilia);
    }

    private static void exibirIngresso(String tipo, Ingresso ingresso) {
        System.out.printf("%s - %s (%s): R$ %.2f%n",
                tipo,
                ingresso.getNomeFilme(),
                ingresso.isDublado() ? "dublado" : "legendado",
                ingresso.getValorReal());
    }
}
