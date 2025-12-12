package ru.job4j.condition;

import condition.Point;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class PointTest {

    @Test
    void when00to20then2() {
        double expected = 2;
        int x1 = 0;
        int y1 = 0;
        int x2 = 2;
        int y2 = 0;
        double output = Point.distance(0, 0, 2, 0);
        assertThat(output).isEqualTo(expected);
    }

    @Test
    void when11to11then1() {
        double expected = 0;
        int x1 = 1;
        int y1 = 1;
        int x2 = 1;
        int y2 = 1;
        double output = Point.distance(1, 1, 1, 1);
        assertThat(output).isEqualTo(expected);
    }

    @Test
    void when00to00then0() {
        double expected = 0;
        int x1 = 0;
        int y1 = 0;
        int x2 = 0;
        int y2 = 0;
        double output = Point.distance(0, 0, 0, 0);
        assertThat(output).isEqualTo(expected);
    }
}