package dailytemperatures;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DailyTemperaturesTest {

    @Test
    void dailyTemperatures() {
        var dailyTemperatures = new DailyTemperatures();
        int[] temperatures = new int[] {73, 74, 75, 71, 69, 72, 76, 73};
        int[] expected = new int[] {1, 1, 4, 2, 1, 1, 0, 0};

        assertArrayEquals(expected, dailyTemperatures.dailyTemperatures(temperatures));
    }

    @Test
    void dailyTemperaturesTwo() {
        var dailyTemperatures = new DailyTemperatures();
        int[] temperatures = new int[] {30, 40, 50, 60};
        int[] expected = new int[] {1, 1, 1, 0};

        assertArrayEquals(expected, dailyTemperatures.dailyTemperatures(temperatures));
    }

    @Test
    void dailyTemperaturesThree() {
        var dailyTemperatures = new DailyTemperatures();
        int[] temperatures = new int[] {30, 60, 90};
        int[] expected = new int[] {1, 1, 0};

        assertArrayEquals(expected, dailyTemperatures.dailyTemperatures(temperatures));
    }

    @Test
    void dailyTemperaturesOneDay() {
        var dailyTemperatures = new DailyTemperatures();
        int[] temperatures = new int[] {68};
        int[] expected = new int[] {0};

        assertArrayEquals(expected, dailyTemperatures.dailyTemperatures(temperatures));
    }

    @Test
    void dailyTemperaturesNeverIncrease() {
        var dailyTemperatures = new DailyTemperatures();
        int[] temperatures = new int[] {68, 67, 66, 65};
        int[] expected = new int[] {0, 0, 0, 0};

        assertArrayEquals(expected, dailyTemperatures.dailyTemperatures(temperatures));
    }

    @Test
    void dailyTemperaturesRepeated() {
        var dailyTemperatures = new DailyTemperatures();
        int[] temperatures = new int[] {73, 74, 74, 74, 74, 72, 76, 73};
        int[] expected = new int[] {1, 5, 4, 3, 2, 1, 0, 0};

        assertArrayEquals(expected, dailyTemperatures.dailyTemperatures(temperatures));
    }

    @Test
    void dailyTemperaturesWarmDaysWithGap() {
        var dailyTemperatures = new DailyTemperatures();
        int[] temperatures = new int[] {73, 74, 64, 64, 63, 62, 76, 73};
        int[] expected = new int[] {1, 5, 4, 3, 2, 1, 0, 0};

        assertArrayEquals(expected, dailyTemperatures.dailyTemperatures(temperatures));
    }


    @Test
    void dailyTemperaturesLongArrayWithRepeatedValues() {
        var dailyTemperatures = new DailyTemperatures();

        int[] temperatures = new int[] {
                73, 74, 64, 64, 63, 62, 76, 73,
                73, 70, 70, 75, 68, 68, 68, 72,
                65, 65, 65, 80, 71, 71, 74, 69,
                69, 77, 60, 60, 60, 61, 85, 85,
                75, 75, 79, 70, 70, 90, 88, 88
        };

        int[] expected = {
                1, 5, 4, 3, 2, 1, 13, 4,
                3, 2, 1, 8, 3, 2, 1, 4,
                3, 2, 1, 11, 2, 1, 3, 2,
                1, 5, 3, 2, 1, 1, 7, 6,
                2, 1, 3, 2, 1, 0, 0, 0
        };

        assertArrayEquals(expected, dailyTemperatures.dailyTemperatures(temperatures));
    }
}