package org.example;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("portal")
public record PortalSettings(String chromeVersion, boolean headlessOnly, int waitSeconds, int settleSeconds, Defaults defaults, Locators locators) {
    public RunInput.BrowserMode effectiveBrowserMode(RunInput.BrowserMode requested) {
        return headlessOnly?RunInput.BrowserMode.HEADLESS:requested;
    }
    public record Defaults(String mobile, String dependency, String name, String ifsc, String accountNumber,
                           String confirmAccountNumber, String accountType, RunInput.OtpMode otpMode,
                           String fixedOtp, RunInput.BrowserMode browserMode,RunInput.PennyDropType pennyDropType) {}
    public record Locators(String otpSubmitXpath, String micrCss, String bankAddressCss) {}
}
