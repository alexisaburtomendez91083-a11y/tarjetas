package com.crud.card.service;

import com.crud.card.model.Card;
import java.util.List;

public interface ICardService {
    List<Card> findAll();
    int save(Card card);
    int update(Card card);
    int delete(int id);
}

