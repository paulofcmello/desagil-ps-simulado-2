package br.edu.insper.desagil.ps.igym;

import java.util.ArrayList;
import java.util.List;

public class Treino {
    private String nome;
    private List<Exercicio> exercicios;

    public Treino(String nome) {
        this.nome = nome;
        this.exercicios = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void adiciona(Exercicio exercicio) {
        exercicios.add(exercicio);
    }

    public int duracao() {
        int segundos = 0;
        for (Exercicio exercicio : exercicios) {
            segundos += exercicio.tempo();
        }
        return segundos / 60;
    }
}
