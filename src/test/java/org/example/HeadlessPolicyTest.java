package org.example;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.SessionNotCreatedException;
import static org.junit.jupiter.api.Assertions.*;

class HeadlessPolicyTest {
    @Test void uatForcesHeadlessEvenForPreviouslySavedVisibleMode() {
        var settings=new PortalSettings("151",true,10,3,null,null);
        var options=ChromeSessionOptions.create(settings,RunInput.BrowserMode.VISIBLE);
        assertTrue(options.getCapability("goog:chromeOptions").toString().contains("--headless=new"));
    }
    @Test void localVisibleAndHeadlessModesRemainSelectable() {
        var settings=new PortalSettings("151",false,10,3,null,null);
        assertFalse(ChromeSessionOptions.create(settings,RunInput.BrowserMode.VISIBLE).getCapability("goog:chromeOptions").toString().contains("--headless=new"));
        assertTrue(ChromeSessionOptions.create(settings,RunInput.BrowserMode.HEADLESS).getCapability("goog:chromeOptions").toString().contains("--headless=new"));
    }
    @Test void startupHintsDoNotExposeRawDriverMessages() {
        assertTrue(ChromeSession.startupHint(new SessionNotCreatedException("Missing X server or $DISPLAY")).contains("headless"));
        assertTrue(ChromeSession.startupHint(new SessionNotCreatedException("Permission denied: private-path")).contains("filesystem"));
        assertFalse(ChromeSession.startupHint(new SessionNotCreatedException("Permission denied: private-path")).contains("private-path"));
    }
}
