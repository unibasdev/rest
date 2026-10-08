package it.unibas.mediapesata;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;
import lombok.extern.slf4j.Slf4j;
import org.glassfish.jersey.server.ServerProperties;
import org.glassfish.jersey.server.filter.RolesAllowedDynamicFeature;

import java.util.Map;

@ApplicationPath("/api/v1")
@Slf4j
public class Applicazione extends Application {

    public Applicazione() {
        log.info("Applicazione creata...");
    }

    @Override
    public Map<String, Object> getProperties() {
        // abilita @RolesAllowed / @DenyAll sulle risorse (non viene registrato automaticamente)
        return Map.of(ServerProperties.PROVIDER_CLASSNAMES, RolesAllowedDynamicFeature.class.getName());
    }

}
