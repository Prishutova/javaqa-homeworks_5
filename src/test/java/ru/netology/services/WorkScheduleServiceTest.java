package ru.netology.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

public class WorkScheduleServiceTest {
    //Задание 2
    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/ForVacation.csv")

    public void shouldCalculateForVacation(int income, int expenses, int threshold, int expected) {
        WorkScheduleService service = new WorkScheduleService();

        int actual = service.calculate(income, expenses, threshold);
        Assertions.assertEquals(expected, actual);
    }

/*
    Задание 1

    @Test

    public void shouldCalculateForVacationIncomeTenThousand() {
        WorkScheduleService service = new WorkScheduleService();

        int income = 10_000;
        int expenses = 3_000;
        int threshold = 20_000;
        int expected = 3;

        int actual = service.calculate(income, expenses, threshold);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldCalculateForVacationIncomeOneHundredThousands() {
        WorkScheduleService service = new WorkScheduleService();

        int income = 100_000;
        int expenses = 60_000;
        int threshold = 150_000;
        int expected = 2;

        int actual = service.calculate(income, expenses, threshold);

        Assertions.assertEquals(expected, actual);
    }
 */
}
