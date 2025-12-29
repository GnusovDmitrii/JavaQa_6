package ru.netology.services;

public class RestService {

    public int calculate(int income, int expenses, int threshold) {
        int restMonths = 0;    // счётчик месяцев отдыха
        int money = 0;         // текущий баланс

        for (int month = 1; month <= 12; month++) {
            if (money >= threshold) {
                // Решаем отдохнуть
                restMonths++;
                money -= expenses;           // вычитаем обязательные траты
                money = money / 3;         // остаток уменьшается в 3 раза (траты на отдых)
            } else {
                // Решаем работать
                money += income;
                money -= expenses;
            }
        }

        return restMonths;
    }
}
