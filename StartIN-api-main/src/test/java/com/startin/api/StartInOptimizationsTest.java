package com.startin.api;

import com.startin.api.model.Opportunity;
import com.startin.api.model.enums.OpportunityStatus;
import com.startin.api.service.AuthService;
import com.startin.api.service.OpportunityService;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class StartInOptimizationsTest {

    @Test
    void filtersExpiredPortugueseDatesAndClosedKeywords() {
        assertTrue(OpportunityService.isDeadlineExpired("Prazo: 23/11/2026 · Brasil", "Edital Saúde", null));
        assertTrue(OpportunityService.isDeadlineExpired("26 a 28 de Agosto de 2026 · Florianópolis/SC", "Startup Summit", null));
        assertTrue(OpportunityService.isDeadlineExpired("Encerrado – 2025 – Brasil", "Inova Startups", null));
        assertTrue(OpportunityService.isDeadlineExpired("Prazo: Fecha hoje · Brasil", "Chamada", LocalDateTime.of(2026, 11, 11, 10, 0)));

        assertFalse(OpportunityService.isDeadlineExpired("Fluxo Contínuo · Recursos: R$ 20,0 mi · Brasil", "Finep COOPERAMAIS", null));
        assertFalse(OpportunityService.isDeadlineExpired("5 a 7 de Maio de 2027 · Gramado/RS · Presencial", "Gramado Summit 2027", null));
        assertFalse(OpportunityService.isDeadlineExpired("Prazo: 26/01/2027 · São Paulo, SP · Brasil", "FAPESP PIPE", null));

        Opportunity closedOpp = new Opportunity();
        closedOpp.setTitle("Edital FAPERJ");
        closedOpp.setMetaInfo("Fluxo Contínuo");
        closedOpp.setStatus(OpportunityStatus.ENCERRADA);
        assertFalse(OpportunityService.isOpportunityActive(closedOpp));
    }

    @Test
    void validatesCnpjCorrectly() {
        assertTrue(AuthService.isValidCnpj("00.000.000/0001-91"));
        assertFalse(AuthService.isValidCnpj("11.111.111/1111-11"));
        assertFalse(AuthService.isValidCnpj("12345"));
    }
}
