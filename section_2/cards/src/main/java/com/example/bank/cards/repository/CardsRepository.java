package com.example.bank.cards.repository;

import com.example.bank.cards.entity.Cards;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CardsRepository extends JpaRepository<Cards, Long> {

    Optional<Cards> findByMobileNumber(String mobileNumber);


    Optional<Cards> findByCardNumber(String cardNumber);


//    @Modifying
//    @Transactional
//    void deleteByMobileNumber(String mobileNumber);
}

