package by.andd3dfx.common;

import org.junit.jupiter.api.Test;

import static by.andd3dfx.common.CountStreamers.count;
import static org.assertj.core.api.Assertions.assertThat;

public class CountStreamersTest {

    @Test
    public void countWithoutOverlapping() {
        int[][] times = {
            {10, 30},
            {40, 50}
        };

        assertThat(count(times)).isEqualTo(1);
    }

    @Test
    public void countWithOverlapping() {
        int[][] times = {
            {10, 30},
            {20, 50}
        };

        assertThat(count(times)).isEqualTo(2);
    }

    @Test
    public void countComplexCase() {
        int[][] times = {
            {10, 30},
            {20, 40},
            {39, 50},
            {60, 110},
            {80, 90},
            {30, 70},
            {10, 120}
        };

        assertThat(count(times)).isEqualTo(4);
    }

    @Test
    public void countWithTouchingIntervals() {
        int[][] times1 = {{10, 30}, {30, 50}};
        int[][] times2 = {{30, 50}, {10, 30}};

        assertThat(count(times1)).isEqualTo(1);
        assertThat(count(times2)).isEqualTo(1);
    }
}
