package ru.netology.stats;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class StatsServiceTest {

    long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

    @Test
    void shouldCalculateSumSales() {
        StatsService service = new StatsService();
        long expected = 180;
        long actual = service.sumSales(sales);
        assertEquals(expected, actual);
    }

    @Test
    void shouldCalculateAverageSales() {
        StatsService service = new StatsService();
        double expected = 15;
        double actual = service.averageSales(sales);
        assertEquals(expected, actual);
    }

    @Test
    void shouldFindMaxSalesMonth() {
        StatsService service = new StatsService();
        int expected = 7;
        int actual = service.findMaxSalesMonth(sales);
        assertEquals(expected, actual);
    }

    @Test
    void shouldFindMinSalesMonth() {
        StatsService service = new StatsService();
        int expected = 8;
        int actual = service.findMinSalesMonth(sales);
        assertEquals(expected, actual);
    }

    @Test
    void shouldCountMonthsLessThenAverage() {
        StatsService service = new StatsService();
        int expected = 5;
        int actual = service.countMonthsLessThenAverage(sales);
        assertEquals(expected, actual);
    }

    @Test
    void shouldCountMonthsMoreThenAverage() {
        StatsService service = new StatsService();
        int expected = 5;
        int actual = service.countMonthsMoreThenAverage(sales);
        assertEquals(expected, actual);
    }
}