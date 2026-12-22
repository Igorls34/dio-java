package aula5.exercicio1;

import java.util.List;

public class Exercicio1Aula5 {

    public static void main(String[] args) {
        CampanhaMarketing campanha = new CampanhaMarketing();
        List<ServicoMensagem> servicos = List.of(
                mensagem -> System.out.println("SMS: " + mensagem),
                mensagem -> System.out.println("E-mail: " + mensagem),
                mensagem -> System.out.println("Redes sociais: " + mensagem),
                mensagem -> System.out.println("WhatsApp: " + mensagem));

        campanha.enviarParaTodos("Confira nossas ofertas da semana!", servicos);
    }
}
