package com.example.shop;

import java.math.BigDecimal;

public final class App {

    private App() {
    }

    public static void main(String[] args) {
        Cart cart = new Cart();
        cart.add(new Item("BOOK-1", new BigDecimal("12.50"), 2));
        cart.add(new Item("PEN-7", new BigDecimal("1.20"), 10));

        System.out.println("Subtotal: " + cart.subtotal());
        System.out.println("With 10% off: " + cart.totalWithDiscount(10));
    }
}
