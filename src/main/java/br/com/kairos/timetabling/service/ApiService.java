package br.com.kairos.timetabling.service;

import br.com.kairos.timetabling.client.http.*;
import br.com.kairos.timetabling.dto.*;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

/**
 * Substitui o antigo ControleHorario.
 * Centraliza todas as chamadas à API.
 */
public class ApiService {
    private static ApiService instance;
    private final ProfessorService professorClient;
    private final DisciplinaService disciplinaClient;


    private ApiService() {
        this.professorClient = new ProfessorHttpClient();
        this.disciplinaClient = new DisciplinaHttpClient();

    }

    public static ApiService getInstance() {
        if (instance == null) {
            instance = new ApiService();
        }
        return instance;
    }

    // ====== MÉTODOS PARA PROFESSOR ======

    public List<ProfessorDTO> getTodosProfessores() {
        try {
            return professorClient.listarTodos();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    /**
     * Cadastra professor apenas com nome (mantendo comportamento original)
     */
    public ProfessorDTO cadastrarProfessor(String nome) {
        try {
            return professorClient.criar(nome);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Cadastra professor com dados completos
     */
    public ProfessorDTO cadastrarProfessorCompleto(ProfessorDTO professor) {
        try {
            return professorClient.criarCompleto(professor);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void removerProfessor(Long id) {
        try {
            professorClient.deletar(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ====== MÉTODOS PARA DISCIPLINA ======

    public List<DisciplinaDTO> getTodasDisciplinas() {
        try {
            return disciplinaClient.listarTodas();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public DisciplinaDTO cadastrarDisciplina(DisciplinaDTO disciplina) {
        try {
            return disciplinaClient.criar(disciplina);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public DisciplinaDTO alterarDisciplina(Long id, DisciplinaDTO disciplina) {
        try {
            return disciplinaClient.atualizar(id, disciplina);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Busca disciplinas de um professor específico
     */
    public List<DisciplinaDTO> getDisciplinasProfessor(String nomeProfessor) {
        try {
            // Primeiro busca o professor pelo nome
            List<ProfessorDTO> professores = professorClient.buscarPorNome(nomeProfessor);
            if (!professores.isEmpty()) {
                // Depois busca as disciplinas dele
                return disciplinaClient.buscarPorProfessor(professores.get(0).getId());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }

    // ====== MÉTODOS PARA SEMESTRE ======

    public List<String> getSemestres() {
        try {
            return semestreClient.listarSemestres();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public String cadastrarSemestre(String nome) {
        try {
            return semestreClient.criar(nome);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}