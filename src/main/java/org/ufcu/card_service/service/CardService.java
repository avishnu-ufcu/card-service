package org.ufcu.card_service.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.ufcu.card_service.domain.Card;
import org.ufcu.card_service.dto.CardResponse;
import org.ufcu.card_service.dto.InitiateCardRequest;
import org.ufcu.card_service.exception.CardException;
import org.ufcu.card_service.repository.CardRepository;

@Service
@RequiredArgsConstructor
public class CardService {

    private final CardRepository cardRepository;

    public CardResponse initiateCard(InitiateCardRequest request) {
        validateRequest(request);

        Card card = mapRequestToEntity(request);
        Card savedCard = cardRepository.save(card);

        return mapEntityToResponse(savedCard);
    }

    private void validateRequest(InitiateCardRequest request) {
        if (request.getCaseId() == null || request.getCaseId().trim().isEmpty()) {
            throw new CardException("Case ID is required");
        }
        if (request.getCustomerId() == null || request.getCustomerId().trim().isEmpty()) {
            throw new CardException("Customer ID is required");
        }
        if (request.getAccountNumber() == null || request.getAccountNumber().trim().isEmpty()) {
            throw new CardException("Account Number is required");
        }
        if (request.getCardType() == null || request.getCardType().trim().isEmpty()) {
            throw new CardException("Card Type is required");
        }
        if (request.getDeliveryMethod() == null || request.getDeliveryMethod().trim().isEmpty()) {
            throw new CardException("Delivery Method is required");
        }
    }

    private Card mapRequestToEntity(InitiateCardRequest request) {
        return Card.builder()
                .caseId(request.getCaseId())
                .customerId(request.getCustomerId())
                .accountNumber(request.getAccountNumber())
                .cardType(request.getCardType())
                .deliveryMethod(request.getDeliveryMethod())
                .cardStatus("INITIATED")
                .createdBy("SYSTEM")
                .updatedBy("SYSTEM")
                .build();
    }

    private CardResponse mapEntityToResponse(Card card) {
        return CardResponse.builder()
                .id(card.getId())
                .caseId(card.getCaseId())
                .customerId(card.getCustomerId())
                .accountNumber(card.getAccountNumber())
                .cardType(card.getCardType())
                .deliveryMethod(card.getDeliveryMethod())
                .cardStatus(card.getCardStatus())
                .cardNumberMasked(card.getCardNumberMasked())
                .issuedAt(card.getIssuedAt())
                .createdAt(card.getCreatedAt())
                .updatedAt(card.getUpdatedAt())
                .createdBy(card.getCreatedBy())
                .updatedBy(card.getUpdatedBy())
                .build();
    }
}
