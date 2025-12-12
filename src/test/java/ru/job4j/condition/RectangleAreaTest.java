package ru.job4j.condition;

import condition.RectangleArea;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class RectangleAreaTest {

    @Test
    void whenP6K2then2() {
        double expected = 2;
        int p = 6;
        int k = 2;
        double output = RectangleArea.square(6, 2);
        assertThat(output).isEqualTo(expected);
    }

    @Test
    void whenP4K5then2() {
        double expected = 0.55;
        int p = 4;
        int k = 5;
        double output = RectangleArea.square(4, 5);
        assertThat(output).isEqualTo(expected, withPrecision(0.01));
    }
}