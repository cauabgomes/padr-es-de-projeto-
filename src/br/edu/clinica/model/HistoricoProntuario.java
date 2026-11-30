package br.edu.clinica.model;

import java.util.ArrayDeque;
import java.util.Deque;

/** Caretaker do padrão Memento. Mantém os snapshots sem conhecer seus detalhes internos. */
public class HistoricoProntuario {
    private final Deque<ProntuarioSnapshot> snapshots = new ArrayDeque<>();

    public void salvar(ProntuarioSnapshot snapshot) {
        if (snapshot != null) {
            snapshots.push(snapshot);
        }
    }

    public ProntuarioSnapshot desfazer() {
        return snapshots.isEmpty() ? null : snapshots.pop();
    }

    public boolean temEstadosParaDesfazer() {
        return !snapshots.isEmpty();
    }
}
