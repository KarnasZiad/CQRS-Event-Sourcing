package ziad.ziad.demoaxon.commons.dtos;

import lombok.*;
import ziad.ziad.demoaxon.query.entities.OperationType;

import java.time.Instant;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OperationDTO {
    private Long id;
    private Instant date;
    private double amount;
    private OperationType type;
    private String accountId;
}
