package ru.netology.services;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

class RestServiceParametrizedTest {

    @ParameterizedTest
    @CsvFileSource(files= "src/test/resources/data.csv", numLinesToSkip = 1)
    void shouldCalculateRestMonths(int income, int expenses, int threshold, int expected) {
        ru.netology.services.RestService service = new ru.netology.services.RestService();
        int result = service.calculate(income, expenses, threshold);
        assertEquals(expected, result);
    }
}
