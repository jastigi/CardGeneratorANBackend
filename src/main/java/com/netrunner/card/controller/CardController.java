package com.netrunner.card.controller;

import com.netrunner.card.model.Card;
import com.netrunner.card.repository.CardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cards")
@CrossOrigin(origins = "http://localhost:4200")
public class CardController {

    @Autowired
    private CardRepository cardRepository;

    @GetMapping
    public List<Card> getAllCards() {
        return cardRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Card> getCardById(@PathVariable Long id) {
        return cardRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Card createCard(@RequestBody Card card) {
        return cardRepository.save(card);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Card> updateCard(@PathVariable Long id, @RequestBody Card cardDetails) {
        return cardRepository.findById(id)
                .map(card -> {
                    card.setSide(cardDetails.getSide());
                    card.setFaction(cardDetails.getFaction());
                    card.setKind(cardDetails.getKind());
                    card.setUniqueCard(cardDetails.isUniqueCard());
                    card.setName(cardDetails.getName());
                    card.setSubtitle(cardDetails.getSubtitle());
                    card.setPrice(cardDetails.getPrice());
                    card.setStrength(cardDetails.getStrength());
                    card.setInfluence(cardDetails.getInfluence());
                    card.setMu(cardDetails.getMu());
                    card.setType(cardDetails.getType());
                    card.setText(cardDetails.getText());
                    card.setFluff(cardDetails.getFluff());
                    card.setLink(cardDetails.getLink());
                    card.setMinDeck(cardDetails.getMinDeck());
                    card.setMaxInfluence(cardDetails.getMaxInfluence());
                    card.setImageData(cardDetails.getImageData());
                    return ResponseEntity.ok(cardRepository.save(card));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCard(@PathVariable Long id) {
        if (cardRepository.existsById(id)) {
            cardRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
