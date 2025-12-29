package ru.netology.services;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RestServiceTest {

    @Test
    void shouldCalculateRestMonthsForIncome10000Expenses3000Threshold20000() {
        ru.netology.services.RestService service = new ru.netology.services.RestService();
        int result = service.calculate(10000, 3000, 20000);
        assertEquals(3, result);
    }

    @Test
    void shouldCalculateRestMonthsForIncome100000Expenses60000Threshold150000() {
        ru.netology.services.RestService service = new ru.netology.services.RestService();
        int result = service.calculate(100000, 60000, 150000);
        assertEquals(2, result);
    }

    @Test
    void shouldReturnZeroIfNeverReachThreshold() {
        ru.netology.services.RestService service = new ru.netology.services.RestService();
        int result = service.calculate(5000, 4000, 100000);
        assertEquals(0, result);
    }

    @Test
    void shouldHandleEdgeCaseWithExactThreshold() {
        ru.netology.services.RestService service = new ru.netology.services.RestService();
        int result = service.calculate(20000, 5000, 15000);
        assertEquals(6, result);  // Проверка граничного случая
    }
}
