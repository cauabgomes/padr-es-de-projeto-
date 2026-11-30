package br.edu.clinica.main;

import br.edu.clinica.model.HistoricoProntuario;
import br.edu.clinica.model.Prontuario;

public class MementoTest {
    public static void main(String[] args) {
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

        System.out.println("Teste do Memento concluído com sucesso!");
    }

    private static void verificar(String esperado, String atual, String etapa) {
        if (!esperado.equals(atual)) {
            throw new AssertionError(etapa + ": esperado '" + esperado
                    + "', mas foi obtido '" + atual + "'");
        }
    }
}
