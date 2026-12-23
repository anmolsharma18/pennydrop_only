package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PortalOriginTest {
    @Test void localOnlyByDefault() {
        assertTrue(PortalController.originAllowed(null,""));
        assertTrue(PortalController.originAllowed("http://localhost:8080",""));
        assertTrue(PortalController.originAllowed("http://127.0.0.1:8080",""));
        assertFalse(PortalController.originAllowed("https://meon-qa.meon.co.in",""));
        assertFalse(PortalController.originAllowed("",""));
        assertFalse(PortalController.originAllowed("null",""));
    }
    @Test void explicitOriginIsAnExactMatch() {
        String allowed="https://meon-qa.meon.co.in";
        assertTrue(PortalController.originAllowed(allowed,allowed));
        assertFalse(PortalController.originAllowed("http://meon-qa.meon.co.in",allowed));
        assertFalse(PortalController.originAllowed(allowed+".evil.invalid",allowed));
        assertFalse(PortalController.originAllowed(allowed+"/pennydrop/",allowed));
        assertFalse(PortalController.originAllowed("https://other.invalid",allowed));
        assertTrue(PortalController.originAllowed("http://localhost:8080",allowed));
    }
}
