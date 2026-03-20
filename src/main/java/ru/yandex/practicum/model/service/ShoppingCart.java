package ru.yandex.practicum.model.service;

import ru.yandex.practicum.model.Food;


public class ShoppingCart {

    private Food[] foods;

    public ShoppingCart(Food[] foods) {
        this.foods = foods;
    }

    //Получить общую сумму товаров в корзине без скидки. Все товары и они без скидки
    public void getPriceWithoutDiscount() {
        double price = 0;
        for (int i = 0; i < foods.length; i++) {
            price += foods[i].getAmount() * foods[i].getPrice();
        }
        System.out.println("ОБЩАЯ сумма товаров без скидки: " + price);
    }

    //Скидка только для красных яблок
    public void getPriceWithDiscount() {
        double totalPrice = 0;
        for (int i = 0; i < foods.length; i++) {
            //Высчитываем скидку
            double discount = (foods[i].getPrice() * foods[i].getAmount()) * foods[i].getDiscount();
            //Находим сумму товара и вычитаем скидку, если она есть
            totalPrice += foods[i].getPrice() * foods[i].getAmount() - discount;
        }
        System.out.println("Сумма товаров со скидкой: " + totalPrice);
    }

    //Скидка только для красных яблок, смотрим только на овощи
    public void getPriceVegetablesProductsWithoutDiscount() {
        double totalPrice = 0;
        for (int i = 0; i < foods.length; i++) {
            if (foods[i].isVegetarian()) {
                totalPrice += foods[i].getAmount() * foods[i].getPrice();
            }
        }
        System.out.println("Цена ВСЕХ вегетарианских продуктов в корзине без скидки: " + totalPrice);
    }

}
