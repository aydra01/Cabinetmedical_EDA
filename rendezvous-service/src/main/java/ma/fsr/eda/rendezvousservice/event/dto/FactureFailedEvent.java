package ma.fsr.eda.rendezvousservice.event.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FactureFailedEvent {
    private String eventId;
    private Long consultationId;
    private String reason;
    private LocalDateTime dateFailure;
}
