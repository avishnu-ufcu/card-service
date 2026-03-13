package org.ufcu.card_service.domain;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "card")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Card {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "case_id", nullable = false, length = 36)
    private String caseId;

    @Column(name = "customer_id", nullable = false, length = 36)
    private String customerId;

    @Column(name = "account_number", nullable = false, length = 100)
    private String accountNumber;

    @Column(name = "card_type", nullable = false, length = 50)
    private String cardType;

    @Column(name = "delivery_method", nullable = false, length = 50)
    private String deliveryMethod;

    @Column(name = "card_status", length = 50)
    private String cardStatus = "INITIATED";

    @Column(name = "card_number_masked", length = 20)
    private String cardNumberMasked;

    @Column(name = "issued_at")
    private LocalDateTime issuedAt;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "created_by", length = 50)
    private String createdBy = "SYSTEM";

    @Column(name = "updated_by", length = 50)
    private String updatedBy = "SYSTEM";
}

