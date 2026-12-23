package org.example;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

public record ScheduleRequest(@NotNull @Valid RunInput input, @NotBlank String scheduledLocalTime,
                              ScheduleFrequency frequency) {
    public ScheduleRequest {
        if (frequency == null) frequency = ScheduleFrequency.ONCE;
    }
    public ScheduleRequest(RunInput input, String scheduledLocalTime) {
        this(input, scheduledLocalTime, ScheduleFrequency.ONCE);
    }
}
