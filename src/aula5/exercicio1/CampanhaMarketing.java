package aula5.exercicio1;

import java.util.List;

public class CampanhaMarketing {

    public void enviarParaTodos(String mensagem, List<ServicoMensagem> servicos) {
        if (mensagem == null || servicos == null) {
            throw new IllegalArgumentException("A mensagem e a lista de serviços são obrigatórias.");
        }
        for (ServicoMensagem servico : servicos) {
            if (servico == null) {
                throw new IllegalArgumentException("A lista de serviços não pode conter valores nulos.");
            }
            servico.receberMensagem(mensagem);
        }
    }
}
