package it.unibas.mediapesata.filtri.eccezioni;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import it.unibas.mediapesata.enums.EStrategiaPersistenza;
import it.unibas.mediapesata.modello.Configurazione;
import it.unibas.mediapesata.persistenza.hibernate.DAOUtilHibernate;
import jakarta.persistence.EntityNotFoundException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import lombok.extern.slf4j.Slf4j;

@Provider
@Slf4j
public class GenericExceptionFilter implements ExceptionMapper<Throwable> {

    private static final ObjectMapper mapper = new ObjectMapper();

    @Override
    public Response toResponse(Throwable ex) {
        try {
            if (Configurazione.getInstance().getStrategiaDb().equals(EStrategiaPersistenza.DB_HIBERNATE) &&
                    DAOUtilHibernate.getSessionFactory().getCurrentSession().isOpen()) {
                log.debug("Effettuo il rollback della transazione");
                DAOUtilHibernate.rollback();
            }
        } catch (Exception e) {
            log.warn("Impossibile effettuare il rollback della transazione {}", e.getMessage(), e);
        }
        log.error("Errore durante la gestione della richiesta {}", ex.getMessage(), ex);
        ObjectNode json = mapper.createObjectNode();
        json.put("error", ex.getMessage());
        return Response.status(getStatus(ex))
                .entity(json.toPrettyString())
                .build();
    }

    private int getStatus(Throwable ex) {
        if (ex instanceof WebApplicationException wae) {
            // eccezioni JAX-RS (es. NotFoundException per una rotta inesistente): conservano il loro status
            return wae.getResponse().getStatus();
        }
        if (ex instanceof EntityNotFoundException) {
            return Response.Status.NOT_FOUND.getStatusCode();
        }
        if (ex instanceof SecurityException) {
            return Response.Status.UNAUTHORIZED.getStatusCode();
        }
        if (ex instanceof jakarta.validation.ValidationException
                || ex instanceof IllegalArgumentException) {
            return Response.Status.BAD_REQUEST.getStatusCode();
        }
        return Response.Status.INTERNAL_SERVER_ERROR.getStatusCode();
    }
}
