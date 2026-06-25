import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record CreateAccessRequestResource(
        @NotBlank
        String requestSystem,
        @NotBlank
        String accessLevel,
        @NotBlank
        String justification,
        @NotNull
        LocalDateTime startDate,
        @NotNull
        LocalDateTime endDate
) {}