package br.com.curso.tarefas.dominio;

public class TarefaUrgente extends Tarefa implements Priorizavel {

    @Override
    public int obterPrioridade() {
        return 3;
    }
}
