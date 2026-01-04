package com.crud.card.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "cards")
public class Card {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_card;

    @Column(length = 300, nullable = false)
    private String name;

    @Column(length = 100, nullable = false)
    private String number;

    @Column(length = 100, nullable = false)
    private String type;

    @Column(nullable = false)
    private int cvv;

    @Column(nullable = false)
    private int status;
}
