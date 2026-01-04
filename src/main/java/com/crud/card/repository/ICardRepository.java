package com.crud.card.repository;

import com.crud.card.model.Card;
import java.util.List;

public interface ICardRepository {
    List<Card> findAll();
    int save(Card card);
    int update(Card card);
    int delete(int id);
}

