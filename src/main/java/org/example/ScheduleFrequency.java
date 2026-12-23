package org.example;

import java.time.Duration;

/** Recurrence choices are fixed-duration intervals anchored to the selected IST start time. */
public enum ScheduleFrequency {
    ONCE("Once", null),
    EVERY_15_MINUTES("Every 15 minutes", Duration.ofMinutes(15)),
    EVERY_30_MINUTES("Every 30 minutes", Duration.ofMinutes(30)),
    EVERY_HOUR("Every hour", Duration.ofHours(1)),
    EVERY_2_HOURS("Every 2 hours", Duration.ofHours(2)),
    EVERY_6_HOURS("Every 6 hours", Duration.ofHours(6)),
    THRICE_A_DAY("Thrice a day", Duration.ofHours(8)),
    TWICE_A_DAY("Twice a day", Duration.ofHours(12)),
    ONCE_A_DAY("Once a day", Duration.ofHours(24));

    private final String label;
    private final Duration interval;

    ScheduleFrequency(String label, Duration interval) {
        this.label = label;
        this.interval = interval;
    }

    public String label() { return label; }
    public boolean recurring() { return interval != null; }
    public Duration interval() { return interval; }
}
