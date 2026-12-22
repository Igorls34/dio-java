package aula4.exercicio3;

public class RelogioAmericano extends Relogio {

    public RelogioAmericano(int hora, int minuto, int segundo) {
        super(hora, minuto, segundo);
    }

    @Override
    protected int getHoraMinima() {
        return 1;
    }

    @Override
    protected int getHoraMaxima() {
        return 12;
    }

    @Override
    public void sincronizarCom(Relogio outroRelogio) {
        if (outroRelogio == null) {
            throw new IllegalArgumentException("O relógio de origem não pode ser nulo.");
        }
        int horaConvertida = outroRelogio.getHora() % 12;
        setHora(horaConvertida == 0 ? 12 : horaConvertida);
        setMinuto(outroRelogio.getMinuto());
        setSegundo(outroRelogio.getSegundo());
    }
}
