package aula4.exercicio2;

public class Exercicio2Aula4 {

    public static void main(String[] args) {
        Gerente gerente = new Gerente("Ana", "ana@empresa.com", "senha-gerente");
        Vendedor vendedor = new Vendedor("Bruno", "bruno@empresa.com", "senha-vendedor");
        Atendente atendente = new Atendente("Carla", "carla@empresa.com", "senha-atendente");

        vendedor.realizarVenda();
        vendedor.realizarVenda();
        atendente.receberPagamento(150.00);

        System.out.println("Gerente administrador: " + gerente.isAdministrador());
        System.out.println("Vendedor administrador: " + vendedor.isAdministrador());
        System.out.println("Vendas consultadas pelo gerente: " + gerente.consultarVendas(vendedor));
        System.out.println(gerente.gerarRelatorioFinanceiro(150.00));
        System.out.printf("Caixa fechado: R$ %.2f%n", atendente.fecharCaixa());

        System.out.println("Login do vendedor: "
                + vendedor.realizarLogin("bruno@empresa.com", "senha-vendedor"));
        vendedor.realizarLogoff();
    }
}
