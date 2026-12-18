package by.andd3dfx.numeric;

import java.util.NavigableSet;
import java.util.TreeMap;

/**
 * <pre>
 * <a href="https://leetcode.com/problems/powx-n/">Task description</a>
 *
 * Raise number a to power p
 *
 * Based on "Stephens - Essential Algorithms"
 * </pre>
 *
 * @see <a href="https://youtu.be/peiEt6TkpLU">Video solution</a>
 */
public class RaiseToPower {

    public static float apply(float a, int p) {
        boolean reversePowerFlag = (p < 0);
        long exponent = Math.abs((long) p);

        float result = 1;
        float base = a;
        while (exponent > 0) {
            if ((exponent & 1) == 1) {
                result *= base;
            }
            base *= base;
            exponent >>= 1;
        }

        if (reversePowerFlag) {
            return 1 / result;
        }
        return result;
    }

    public static float applyEnhanced(float a, int p) {
        boolean reversePowerFlag = (p < 0);
        long exponent = Math.abs((long) p);

        // Calculate a, a^2, a^4 , a^8 etc, until we get a^N, where N + 1 > exponent
        TreeMap<Long, Float> map = new TreeMap<>();
        map.put(1L, a);
        for (long power = 1; 2 * power < exponent; power *= 2) {
            map.put(2 * power, map.get(power) * map.get(power));
        }

        // Use {a, a^2, ...} to calculate a^P
        NavigableSet<Long> descendingKeySet = map.descendingKeySet();
        float result = 1;
        for (Long power : descendingKeySet) {
            while (exponent >= power) {
                result *= map.get(power);
                exponent -= power;
                // System.out.println(power);
            }
        }

        if (reversePowerFlag) {
            return 1 / result;
        }
        return result;
    }
}
