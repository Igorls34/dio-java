package aula4.exercicio2;

public class Gerente extends Usuario {

    public Gerente(String nome, String email, String senha) {
        super(nome, email, senha, true);
    }

    public String gerarRelatorioFinanceiro(double faturamento) {
        if (!Double.isFinite(faturamento) || faturamento < 0) {
            throw new IllegalArgumentException("O faturamento deve ser positivo.");
        }
        return String.format("Relatório financeiro - faturamento: R$ %.2f", faturamento);
    }

    public int consultarVendas(Vendedor... vendedores) {
        int totalVendas = 0;
        for (Vendedor vendedor : vendedores) {
            if (vendedor == null) {
                throw new IllegalArgumentException("A lista de vendedores não pode conter valores nulos.");
            }
            totalVendas += vendedor.getQuantidadeVendas();
        }
        return totalVendas;
    }
}
