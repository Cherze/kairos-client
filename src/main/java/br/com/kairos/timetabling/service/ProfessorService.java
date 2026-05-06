package br.com.kairos.timetabling.service;


import java.io.IOException;
import java.util.List;
import br.com.kairos.timetabling.dto.ProfessorDto;

public class ProfessorService {
    private final ApiClient apiClient;

    public ProfessorService() {
        this.apiClient = ApiClient.getInstance();
    }

    public List<ProfessorDto> listarProfessores() throws IOException {
        return apiClient.doGetList("/professores", ProfessorDto.class);
    }

    public ProfessorDto buscarProfessor(Long id) throws IOException {
        return apiClient.doGet("/professores/" + id, ProfessorDto.class);
    }

    public ProfessorDto criarProfessor(ProfessorDto professor) throws IOException {
        return apiClient.doPost("/professores", professor, ProfessorDto.class);
    }

    public void deletarProfessor(Long id) throws IOException {
        apiClient.doDelete("/professores/" + id);
    }
}