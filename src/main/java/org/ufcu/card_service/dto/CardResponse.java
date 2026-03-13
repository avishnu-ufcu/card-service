package org.ufcu.card_service.dto;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CardResponse {
    private Long id;
    private String caseId;
    private String customerId;
    private String accountNumber;
    private String cardType;
    private String deliveryMethod;
    private String cardStatus;
    private String cardNumberMasked;
    private LocalDateTime issuedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
}
