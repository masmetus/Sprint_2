package ru.yandex.practicum.model.service;

import ru.yandex.practicum.model.Food;


public class ShoppingCart {

    private Food[] foods;

    public ShoppingCart(Food[] foods) {
        this.foods = foods;
    }

    //Получить общую сумму товаров в корзине без скидки. Все товары и они без скидки
    public double getPriceWithoutDiscount() {
        double price = 0;
        for (int i = 0; i < foods.length; i++) {
            price += foods[i].getAmount() * foods[i].getPrice();
        }
        return price;
    }

    //Скидка только для красных яблок
    public double getPriceWithDiscount() {
        double totalPrice = 0;
        for (int i = 0; i < foods.length; i++) {
            //Высчитываем скидку
            double discount = (foods[i].getPrice() * foods[i].getAmount()) * foods[i].getDiscount();
            //Находим сумму товара и вычитаем скидку, если она есть
            totalPrice += foods[i].getPrice() * foods[i].getAmount() - discount;
        }
        return totalPrice;
    }

    //Скидка только для красных яблок, смотрим только на овощи
    public double getPriceVegetablesProductsWithoutDiscount() {
        double totalPrice = 0;
        for (int i = 0; i < foods.length; i++) {
            if (foods[i].isVegetarian()) {
                totalPrice += foods[i].getAmount() * foods[i].getPrice();
            }
        }
       return totalPrice;
    }

}
