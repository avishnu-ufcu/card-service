package org.ufcu.card_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.ufcu.card_service.domain.Card;

@Repository
public interface CardRepository extends JpaRepository<Card, Long> {
}
