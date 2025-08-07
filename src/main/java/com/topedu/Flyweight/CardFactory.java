package com.topedu.Flyweight;

import java.util.HashMap;
import java.util.Map;

public class CardFactory {

    private Map<String, Card> cards = new HashMap<>();

    public Card drawCard(String cardName) {
        if(!cards.containsKey(cardName)) {
            cards.put(cardName, new DisneyCard(cardName));
        }

        return cards.get(cardName);
    }
}
