package br.edu.clinica.model;

/** Memento: representa um estado imutável do prontuário. */
public final class ProntuarioSnapshot {
    private final String texto;

    public ProntuarioSnapshot(String texto) {
        this.texto = texto == null ? "" : texto;
    }

    public String getTexto() {
        return texto;
    }
}
