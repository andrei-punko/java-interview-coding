package by.andd3dfx.dynamic;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

/**
 * <pre>
 * <a href="https://leetcode.com/problems/sliding-puzzle/description/">Task description</a>
 *
 * On an 2 x 3 board, there are five tiles labeled from 1 to 5, and an empty square represented by 0.
 * A move consists of choosing 0 and a 4-directionally adjacent number and swapping it.
 *
 * The state of the board is solved if and only if the board is [[1,2,3],[4,5,0]].
 *
 * Given the puzzle board board, return the least number of moves required so that the state of the board is solved.
 * If it is impossible for the state of the board to be solved, return -1.
 *
 *
 * Example 1:
 * <img src="https://assets.leetcode.com/uploads/2021/06/29/slide1-grid.jpg"/>
 * Input: board = [[1,2,3],[4,0,5]]
 * Output: 1
 * Explanation: Swap the 0 and the 5 in one move.
 *
 * Example 2:
 * <img src="https://assets.leetcode.com/uploads/2021/06/29/slide2-grid.jpg"/>
 * Input: board = [[1,2,3],[5,4,0]]
 * Output: -1
 * Explanation: No number of moves will make the board solved.
 *
 * Example 3:
 * <img src="https://assets.leetcode.com/uploads/2021/06/29/slide3-grid.jpg"/>
 * Input: board = [[4,1,2],[5,0,3]]
 * Output: 5
 * Explanation: 5 is the smallest number of moves that solves the board.
 * An example path:
 * After move 0: [[4,1,2],[5,0,3]]
 * After move 1: [[4,1,2],[0,5,3]]
 * After move 2: [[0,1,2],[4,5,3]]
 * After move 3: [[1,0,2],[4,5,3]]
 * After move 4: [[1,2,0],[4,5,3]]
 * After move 5: [[1,2,3],[4,5,0]]
 * </pre>
 */
public class SlidingPuzzle {

    private final static String TARGET = "123450";

    public static int slidingPuzzle(int[][] board) {
        StringBuilder startBuilder = new StringBuilder();
        for (int[] row : board) {
            for (int num : row) {
                startBuilder.append(num);
            }
        }
        String start = startBuilder.toString();
        if (TARGET.equals(start)) {
            return 0;
        }

        // Valid neighbor indices for each position in a flattened 2x3 grid
        int[][] neighbors = {
            {1, 3},       // index 0
            {0, 2, 4},    // index 1
            {1, 5},       // index 2
            {0, 4},       // index 3
            {1, 3, 5},    // index 4
            {2, 4}        // index 5
        };

        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();

        queue.offer(start);
        visited.add(start);
        int moves = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            moves++;

            for (int i = 0; i < size; i++) {
                String current = queue.poll();
                int zeroIdx = current.indexOf('0');

                for (int nextIdx : neighbors[zeroIdx]) {
                    String nextState = swap(current, zeroIdx, nextIdx);
                    if (TARGET.equals(nextState)) {
                        return moves;
                    }

                    if (visited.add(nextState)) {
                        queue.offer(nextState);
                    }
                }
            }
        }

        return -1;
    }

    private static String swap(String s, int i, int j) {
        char[] chars = s.toCharArray();
        char temp = chars[i];
        chars[i] = chars[j];
        chars[j] = temp;
        return new String(chars);
    }
}
