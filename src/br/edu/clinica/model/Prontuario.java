package br.edu.clinica.model;

/** Originator do padrão Memento. */
public class Prontuario {
    private String texto;

    public Prontuario() {
        this("");
    }

    public Prontuario(String texto) {
        this.texto = texto == null ? "" : texto;
    }

    public void alterar(String novoTexto) {
        texto = novoTexto == null ? "" : novoTexto;
    }

    public String getTexto() {
        return texto;
    }

    public ProntuarioSnapshot criarSnapshot() {
        return new ProntuarioSnapshot(texto);
    }

    public void restaurar(ProntuarioSnapshot snapshot) {
        if (snapshot != null) {
            texto = snapshot.getTexto();
        }
    }
}
