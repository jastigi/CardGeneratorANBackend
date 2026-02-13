package com.netrunner.card.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Card {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String side;
    private String faction;
    private String kind;
    private boolean uniqueCard;
    private String name;
    private String subtitle;
    private String price;
    private String strength;
    private Integer influence;
    private Integer mu;
    private String type;
    @Column(length = 2000)
    private String text;
    @Column(length = 1000)
    private String fluff;
    private Integer link;
    private Integer minDeck;
    private Integer maxInfluence;

    @Lob
    @Column(length = 1000000)
    private String imageData;
}
