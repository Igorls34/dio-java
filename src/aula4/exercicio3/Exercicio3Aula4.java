package aula4.exercicio3;

public class Exercicio3Aula4 {

    public static void main(String[] args) {
        Relogio brasileiro = new RelogioBrasileiro(14, 30, 45);
        Relogio americano = new RelogioAmericano(9, 15, 0);

        System.out.println("Relógio brasileiro: " + brasileiro.getHorario());
        System.out.println("Relógio americano: " + americano.getHorario());

        americano.sincronizarCom(brasileiro);
        System.out.println("Relógio americano sincronizado: " + americano.getHorario());

        brasileiro.sincronizarCom(americano);
        System.out.println("Relógio brasileiro sincronizado: " + brasileiro.getHorario());
    }
}
