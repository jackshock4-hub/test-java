package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CartTest {

    private Cart cart;

    @BeforeEach
    void setUp() {
        cart = new Cart();
    }

    @Test
    void emptyCartHasZeroSubtotal() {
        assertTrue(cart.isEmpty());
        assertEquals(BigDecimal.ZERO, cart.subtotal());
    }

    @Test
    void subtotalSumsLineTotals() {
        cart.add(new Item("A", new BigDecimal("2.50"), 2));
        cart.add(new Item("B", new BigDecimal("1.00"), 3));
        assertEquals(new BigDecimal("8.00"), cart.subtotal());
    }

    @Test
    void removeDeletesMatchingSku() {
        cart.add(new Item("A", BigDecimal.ONE, 1));
        assertTrue(cart.remove("A"));
        assertFalse(cart.remove("A"));
        assertTrue(cart.isEmpty());
    }

    @Test
    void discountIsRoundedToCents() {
        cart.add(new Item("A", new BigDecimal("10.00"), 1));
        assertEquals(new BigDecimal("9.00"), cart.totalWithDiscount(10));
    }

    @Test
    void invalidDiscountIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> cart.totalWithDiscount(-1));
        assertThrows(IllegalArgumentException.class, () -> cart.totalWithDiscount(101));
    }

    @Test
    void itemsViewIsReadOnly() {
        assertThrows(UnsupportedOperationException.class,
                () -> cart.items().add(new Item("A", BigDecimal.ONE, 1)));
    }
}
