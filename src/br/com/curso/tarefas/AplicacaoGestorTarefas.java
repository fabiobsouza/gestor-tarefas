package br.com.curso.tarefas;

import br.com.curso.tarefas.dominio.GestorTarefas;
import br.com.curso.tarefas.dominio.Responsavel;
import br.com.curso.tarefas.dominio.TarefaComum;
import br.com.curso.tarefas.dominio.TarefaUrgente;
import java.math.BigDecimal;
import java.time.LocalDate;

public class AplicacaoGestorTarefas {

    public static void main(String[] args) {
        System.out.println("=== GESTOR DE TAREFAS ===");

        Responsavel responsavel = new Responsavel();
        responsavel.cadastrar("F12345", "Marina Souza");

        TarefaComum revisarRequisitos = new TarefaComum();
        revisarRequisitos.cadastrar(
                "TAR-001",
                "Revisar requisitos",
                "Conferir os requisitos do projeto",
                3,
                LocalDate.of(2026, 10, 10),
                new BigDecimal("150.00"),
                responsavel
        );

        TarefaComum implementarTela = new TarefaComum();
        implementarTela.cadastrar(
                "TAR-002",
                "Implementar a tela inicial",
                "Criar a estrutura visual inicial",
                2,
                LocalDate.of(2026, 10, 12),
                new BigDecimal("300.00"),
                responsavel
        );

        TarefaUrgente validarAplicacao = new TarefaUrgente();
        validarAplicacao.cadastrar(
                "TAR-003",
                "Validar a aplicação",
                "Executar os testes previstos",
                1,
                LocalDate.of(2026, 10, 13),
                new BigDecimal("80.00"),
                responsavel
        );

        GestorTarefas gestor = new GestorTarefas();
        gestor.adicionar(revisarRequisitos);
        gestor.adicionar(implementarTela);
        gestor.adicionar(validarAplicacao);

        System.out.println("Quantidade de tarefas: " + gestor.obterQuantidade());

        System.out.println(
                "Tarefas pendentes: " + gestor.contarPendentes()
        );
        gestor.iniciarTarefasPendentes();

        System.out.println();
        System.out.println("=== RESUMO FINAL ===");
        gestor.exibirTarefasDoResponsavel("Marina Souza");
    }
}
