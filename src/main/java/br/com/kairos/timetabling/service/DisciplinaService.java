package br.com.kairos.timetabling.service;


import br.com.kairos.timetabling.dto.DisciplinaDto;
import java.io.IOException;
import java.util.List;

public class DisciplinaService {
    private final ApiClient apiClient;

    public DisciplinaHttpClient() {
        this.apiClient = ApiClient.getInstance();
    }

    public List<DisciplinaDto> listarTodas() throws IOException, InterruptedException {
        return apiClient.doGetList("/disciplinas", DisciplinaDto.class);
    }

    public DisciplinaDto criar(DisciplinaDto disciplina) throws IOException, InterruptedException {
        return apiClient.doPost("/disciplinas", disciplina, DisciplinaDto.class);
    }

    public DisciplinaDto atualizar(Long id, DisciplinaDto disciplina) throws IOException, InterruptedException {
        return apiClient.doPut("/disciplinas/" + id, disciplina, DisciplinaDto.class);
    }

    public void deletar(Long id) throws IOException, InterruptedException {
        apiClient.doDelete("/disciplinas/" + id);
    }

    public List<DisciplinaDto> buscarPorProfessor(Long professorId) throws IOException, InterruptedException {
        return apiClient.doGetList("/disciplinas/professor/" + professorId, DisciplinaDto.class);
    }
}