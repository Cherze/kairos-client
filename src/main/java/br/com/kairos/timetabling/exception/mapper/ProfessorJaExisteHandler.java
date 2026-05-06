package br.com.kairos.timetabling.exception.mapper;


import jakarta.ws.rs.core.Response;
import br.com.kairos.timetabling.exception.ProfessorJaExisteException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class ProfessorJaExisteHandler implements ExceptionMapper<ProfessorJaExisteException> {
    @Override
    public Response toResponse(ProfessorJaExisteException e) {
        return Response.status(Response.Status.BAD_REQUEST).entity(e.getMessage()).build();
    }
}


