package org.ufcu.card_service.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.ufcu.card_service.dto.CardResponse;
import org.ufcu.card_service.dto.InitiateCardRequest;
import org.ufcu.card_service.service.CardService;

@RestController
@RequestMapping("/api/v1/onboarding/retail")
@RequiredArgsConstructor
public class CardController {

    private final CardService cardService;

    @PostMapping("/debit-card")
    public ResponseEntity<CardResponse> initiateCard(@RequestBody InitiateCardRequest request) {
        CardResponse response = cardService.initiateCard(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
