package br.edu.clinica.service;

import br.edu.clinica.model.HistoricoProntuario;
import br.edu.clinica.model.Prontuario;

public class ProntuarioService {
    private final Prontuario prontuario = new Prontuario();
    private final HistoricoProntuario historico = new HistoricoProntuario();

    public void escrever(String texto){
        historico.salvar(prontuario.criarSnapshot());
        prontuario.alterar(texto);
        System.out.println("[Service] Prontuário agora: " + prontuario.getTexto());
    }

    public void desfazer(){
        if (historico.temEstadosParaDesfazer()) {
            prontuario.restaurar(historico.desfazer());
            System.out.println("[Service] (undo) Restaurado: " + prontuario.getTexto());
        } else {
            System.out.println("[Service] Não há estados anteriores para desfazer.");
        }
    }

    public String getTextoAtual() {
        return prontuario.getTexto();
    }
}
