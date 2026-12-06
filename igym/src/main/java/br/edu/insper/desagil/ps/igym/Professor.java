package br.edu.insper.desagil.ps.igym;

import java.util.ArrayList;
import java.util.List;

public class Professor {
    private String cref;
    private String nome;
    private int limite;
    private List<Aluno> alunos;

    public Professor(String cref, String nome, int limite) {
        this.cref = cref;
        this.nome = nome;
        this.limite = limite;
        this.alunos = new ArrayList<>();
    }

    public String getCref() {
        return cref;
    }

    public String getNome() {
        return nome;
    }

    public int getLimite() {
        return limite;
    }

    public boolean disponivel() {
        return alunos.size() < limite;
    }

    public void orienta(Aluno aluno) {
        alunos.add(aluno);
    }

    public void prescreve(Aluno aluno, Treino treino) {
        if (alunos.contains(aluno)) {
            aluno.adiciona(treino);
        }
    }
}
