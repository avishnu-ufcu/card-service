package org.ufcu.card_service.dto;

import lombok.*;
import jakarta.validation.constraints.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InitiateCardRequest {

    @NotBlank(message = "Case ID is required")
    @Size(max = 50, message = "Case ID must not exceed 50 characters")
    private String caseId;

    @NotBlank(message = "Customer ID is required")
    @Size(max = 50, message = "Customer ID must not exceed 50 characters")
    private String customerId;

    @NotBlank(message = "Account Number is required")
    @Size(min = 5, max = 20, message = "Account Number must not exceed 20 characters")
    private String accountNumber;

    @NotBlank(message = "Card Type is required")
    private String cardType;

    @NotBlank(message = "Delivery Method is required")
    private String deliveryMethod;
}
