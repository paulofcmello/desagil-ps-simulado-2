package br.edu.insper.desagil.ps.igym;

import java.util.ArrayList;
import java.util.List;

public class Academia {
    private String nome;
    private String endereco;
    private List<Professor> professores;
    private List<Aluno> alunos;

    public Academia(String nome, String endereco, List<Professor> professores) {
        this.nome = nome;
        this.endereco = endereco;
        this.professores = professores;
        this.alunos = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    private Professor professorDisponivel() {
        for (Professor professor : professores) {
            if (professor.disponivel()) {
                return professor;
            }
        }
        return null;
    }

    public boolean matricula(Aluno aluno, Plano plano) {
        Professor professor = professorDisponivel();
        if (professor == null) {
            return false;
        }
        aluno.setPlano(plano);
        professor.orienta(aluno);
        alunos.add(aluno);
        return true;
    }

    public double receita() {
        double soma = 0;
        for (Aluno aluno : alunos) {
            if (aluno.ativo()) {
                soma += aluno.getPlano().mensalidade();
            }
        }
        return soma;
    }
}
