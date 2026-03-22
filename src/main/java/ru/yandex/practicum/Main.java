package ru.yandex.practicum;


import ru.yandex.practicum.model.Apple;
import ru.yandex.practicum.model.Food;
import ru.yandex.practicum.model.Meat;
import ru.yandex.practicum.model.constants.Colour;
import ru.yandex.practicum.model.service.ShoppingCart;

public class Main {
    public static void main(String[] args) {
        Meat meat = new Meat(5, 100);
        Apple redApple = new Apple(10, 50, Colour.COLOR_RED);
        Apple greenApple = new Apple(8, 60, Colour.COLOR_GREEN);

        Food[] foods = {meat, redApple, greenApple};

        ShoppingCart shoppingCart = new ShoppingCart(foods);

        System.out.println("Цена всей корзины без скидки: " + shoppingCart.getPriceWithoutDiscount());
        System.out.println("Цена всей корзины с учётом скидки: " + shoppingCart.getPriceWithDiscount());
        System.out.println("Цена всех овощей в корзине: " + shoppingCart.getPriceVegetablesProductsWithoutDiscount());



    }
}