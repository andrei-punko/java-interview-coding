package by.andd3dfx.sorting;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class BucketSortTest {

    @Test
    public void applyForEmpty() {
        Integer[] array = {};

        BucketSort.apply(array);

        assertThat(array).isEqualTo(new Integer[]{});
    }

    @Test
    public void applyForInt() {
        Integer[] array = {4, 1, 6, 9, -2, 8, 5};

        BucketSort.apply(array);

        assertThat(array).isEqualTo(new Integer[]{-2, 1, 4, 5, 6, 8, 9});
    }

    @Test
    public void applyForDouble() {
        Double[] array = {21.3, 2.3, -3.4, 43.7, 4.5, -23.1, 5.2};

        BucketSort.apply(array);

        assertThat(array).isEqualTo(new Double[]{-23.1, -3.4, 2.3, 4.5, 5.2, 21.3, 43.7});
    }

    @Test
    public void applyForDoubleExtremeValues() {
        Double[] array = {Double.MAX_VALUE, -Double.MAX_VALUE, 0.0};

        BucketSort.apply(array);

        assertThat(array).isEqualTo(new Double[]{-Double.MAX_VALUE, 0.0, Double.MAX_VALUE});
    }

    @Test
    public void applyForFloat() {
        Float[] array = {21.3f, 2.3f, -3.4f, 43.7f, 4.5f, -23.1f, 5.2f};

        BucketSort.apply(array);

        assertThat(array).isEqualTo(new Float[]{-23.1f, -3.4f, 2.3f, 4.5f, 5.2f, 21.3f, 43.7f});
    }

    @Test
    public void applyForShort() {
        Short[] array = {300, -2, Short.MIN_VALUE, 0, Short.MAX_VALUE};

        BucketSort.apply(array);

        assertThat(array).isEqualTo(new Short[]{Short.MIN_VALUE, -2, 0, 300, Short.MAX_VALUE});
    }
}
