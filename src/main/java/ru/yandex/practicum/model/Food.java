package ru.yandex.practicum.model;


public abstract class Food implements Discountable {
    // Можно и протектед, но при всё уважении, приват это золотой стандарт
    private int amount;
    private double price;
    private boolean isVegetarian;

    public Food(int amount, double price, boolean isVegetarian) {
        this.amount = amount;
        this.price = price;
        this.isVegetarian = isVegetarian;
    }

    public double getPrice() {
        return price;
    }

    public int getAmount() {
        return amount;
    }

    public boolean isVegetarian() {
        return isVegetarian;
    }

    public abstract double getDiscount();

}
