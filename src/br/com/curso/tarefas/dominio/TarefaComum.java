package br.com.curso.tarefas.dominio;

public class TarefaComum extends Tarefa implements Priorizavel {

    @Override
    public int obterPrioridade() {
        return 1;
    }
}
