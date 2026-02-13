package com.contabilidad.backend.service;


import com.contabilidad.backend.model.Card;
import com.contabilidad.backend.repository.CardRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CardService {

    private final CardRepository cardRepository;

    public CardService(CardRepository cardRepository){
        this.cardRepository = cardRepository;
    }

    public List<Card> findAll(){
        return cardRepository.findAll();
    }

}
