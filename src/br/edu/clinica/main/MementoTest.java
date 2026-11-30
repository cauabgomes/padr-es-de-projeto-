package br.edu.clinica.main;

import br.edu.clinica.model.HistoricoProntuario;
import br.edu.clinica.model.Prontuario;
import br.edu.clinica.model.ProntuarioSnapshot;
import br.edu.clinica.service.ProntuarioService;

public class MementoTest {
    public static void main(String[] args) {
        testarSalvarAlterarERestaurar();
        testarHistoricoVazio();
        testarImutabilidadeDoSnapshot();
        testarIntegracaoComProntuarioService();

        System.out.println("Teste do Memento concluído com sucesso!");
    }

    private static void testarSalvarAlterarERestaurar() {
        Prontuario prontuario = new Prontuario();
        HistoricoProntuario historico = new HistoricoProntuario();

        prontuario.alterar("Entrada 1");
        historico.salvar(prontuario.criarSnapshot());

        prontuario.alterar("Entrada 2");
        historico.salvar(prontuario.criarSnapshot());

        prontuario.alterar("Entrada 3");

        prontuario.restaurar(historico.desfazer());
        verificar("Entrada 2", prontuario.getTexto(), "primeiro desfazer");

        prontuario.restaurar(historico.desfazer());
        verificar("Entrada 1", prontuario.getTexto(), "segundo desfazer");
    }

    private static void testarHistoricoVazio() {
        HistoricoProntuario historico = new HistoricoProntuario();

        if (historico.desfazer() != null) {
            throw new AssertionError("desfazer com histórico vazio deveria retornar null");
        }

        if (historico.temEstadosParaDesfazer()) {
            throw new AssertionError("histórico vazio não deveria ter estados para desfazer");
        }
    }

    private static void testarImutabilidadeDoSnapshot() {
        Prontuario prontuario = new Prontuario("Entrada original");
        ProntuarioSnapshot snapshot = prontuario.criarSnapshot();

        prontuario.alterar("Entrada alterada");

        verificar("Entrada original", snapshot.getTexto(), "snapshot imutável");
        verificar("Entrada alterada", prontuario.getTexto(), "estado atual após alteração");
    }

    private static void testarIntegracaoComProntuarioService() {
        ProntuarioService service = new ProntuarioService();

        service.escrever("Entrada 1");
        service.escrever("Entrada 2");
        verificar("Entrada 2", service.getTextoAtual(), "estado atual do serviço");

        service.desfazer();
        verificar("Entrada 1", service.getTextoAtual(), "primeiro desfazer pelo serviço");

        service.desfazer();
        verificar("", service.getTextoAtual(), "segundo desfazer pelo serviço");
    }

    private static void verificar(String esperado, String atual, String etapa) {
        if (!esperado.equals(atual)) {
            throw new AssertionError(etapa + ": esperado '" + esperado
                    + "', mas foi obtido '" + atual + "'");
        }
    }
}
