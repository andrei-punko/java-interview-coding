package by.andd3dfx.dynamic;

import org.junit.jupiter.api.Test;

import static by.andd3dfx.dynamic.SlidingPuzzle.slidingPuzzle;
import static org.assertj.core.api.Assertions.assertThat;

class SlidingPuzzleTest {

    @Test
    void testSlidingPuzzleSimple() {
        assertThat(slidingPuzzle(new int[][]{
            {1, 2, 3},
            {4, 0, 5}
        })).isEqualTo(1);
    }

    @Test
    void testSlidingPuzzleNoSolution() {
        assertThat(slidingPuzzle(new int[][]{
            {1, 2, 3},
            {5, 4, 0}
        })).isEqualTo(-1);
    }

    @Test
    void testSlidingPuzzleComplex() {
        assertThat(slidingPuzzle(new int[][]{
            {4, 1, 2},
            {5, 0, 3}
        })).isEqualTo(5);
    }
}
