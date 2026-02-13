package com.contabilidad.backend.mapper;

import com.contabilidad.backend.dto.CardRequestDTO;
import com.contabilidad.backend.model.Card;
import com.contabilidad.backend.model.User;

public class CardMapper {
    public static Card toCard(CardRequestDTO cardRequestDTO){
        if (cardRequestDTO == null) return null;
        Card card = new Card();
        card.setBank(cardRequestDTO.getBank());
        card.setType(cardRequestDTO.getType());
        card.setName(cardRequestDTO.getName());

        if (cardRequestDTO.getUserId() != null){
            User user = new User();
            user.setId(cardRequestDTO.getUserId());
            card.setUser(user);
        }
        return  card;
    }
}
