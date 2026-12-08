package br.com.curso.tarefas.dominio;

import java.util.ArrayList;
import java.util.List;

public class GestorTarefas {

    private final List<Tarefa> tarefas = new ArrayList<>();

    public void adicionar(Tarefa tarefa) {
        tarefas.add(tarefa);
    }

    public int obterQuantidade() {
        return tarefas.size();
    }

    public Tarefa buscarPorCodigo(String codigo) {
        for (Tarefa tarefa : tarefas) {
            if (tarefa.possuiCodigo(codigo)) {
                return tarefa;
            }
        }

        return null;
    }

    public void iniciarTarefasPendentes() {
        for (Tarefa tarefa : tarefas) {
            if (tarefa.estaPendente()) {
                tarefa.iniciar();
            }
        }
    }

    public int contarPendentes() {
        int quantidade = 0;

        for (Tarefa tarefa : tarefas) {
            if (tarefa.estaPendente()) {
                quantidade++;
            }
        }

        return quantidade;
    }

    public int contarConcluidas() {
        int quantidade = 0;

        for (Tarefa tarefa : tarefas) {
            if (tarefa.estaConcluida()) {
                quantidade++;
            }
        }

        return quantidade;
    }

    public void exibirTarefasDoResponsavel(String nomeResponsavel) {
        for (Tarefa tarefa : tarefas) {
            if (tarefa.obterNomeResponsavel().equals(nomeResponsavel)) {
                System.out.println(
                        tarefa.obterCodigo()
                        + " - "
                        + tarefa.obterTitulo()
                        + " - "
                        + tarefa.obterSituacao()
                );
            }
        }
    }
}
