package com.rafaelsv9.beerstock;

public class Beer {
    private Long id;
    private String name;
    private String brand;
    private int max;
    private int quantity;

    public Beer() {}

    public Beer(Long id, String name, String brand, int max, int quantity) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.max = max;
        this.quantity = quantity;
    }

    // Getters e setters omitidos para brevidade
}