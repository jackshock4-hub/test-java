package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class ItemTest {

    @Test
    void lineTotalMultipliesPriceByQuantity() {
        Item item = new Item("A", new BigDecimal("3.25"), 4);
        assertEquals(new BigDecimal("13.00"), item.lineTotal());
    }

    @Test
    void rejectsBlankSku() {
        assertThrows(IllegalArgumentException.class, () -> new Item(" ", BigDecimal.ONE, 1));
    }

    @Test
    void rejectsNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> new Item("A", new BigDecimal("-1"), 1));
    }

    @Test
    void rejectsNonPositiveQuantity() {
        assertThrows(IllegalArgumentException.class, () -> new Item("A", BigDecimal.ONE, 0));
    }

    @Test
    void rejectsNullSku() {
        assertThrows(NullPointerException.class, () -> new Item(null, BigDecimal.ONE, 1));
    }
}
