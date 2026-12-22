package aula4.exercicio3;

public class RelogioBrasileiro extends Relogio {

    public RelogioBrasileiro(int hora, int minuto, int segundo) {
        super(hora, minuto, segundo);
    }

    @Override
    protected int getHoraMinima() {
        return 0;
    }

    @Override
    protected int getHoraMaxima() {
        return 23;
    }

    @Override
    public void sincronizarCom(Relogio outroRelogio) {
        if (outroRelogio == null) {
            throw new IllegalArgumentException("O relógio de origem não pode ser nulo.");
        }
        setHora(outroRelogio.getHora());
        setMinuto(outroRelogio.getMinuto());
        setSegundo(outroRelogio.getSegundo());
    }
}
