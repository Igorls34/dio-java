package aula5.exercicio2;

public enum CategoriaProduto {
    ALIMENTACAO(0.01),
    SAUDE_E_BEM_ESTAR(0.015),
    VESTUARIO(0.025),
    CULTURA(0.04);

    private final double aliquota;

    CategoriaProduto(double aliquota) {
        this.aliquota = aliquota;
    }

    public double getAliquota() {
        return aliquota;
    }
}
