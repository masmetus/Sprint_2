package ru.yandex.practicum.model;

import ru.yandex.practicum.model.constants.Colour;
import ru.yandex.practicum.model.constants.Discount;

public class Apple extends Food {

    private String color;

    public Apple(int count, double price, String color) {
        super(count, price, true);
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    @Override
    public double getDiscount() {
        if (Colour.COLOR_RED.equals(getColor())) {
            return Discount.DISCOUNT;
        }
        return 0;
    }
}
