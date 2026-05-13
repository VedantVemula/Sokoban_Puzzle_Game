package MyPack;

import java.util.*;

public class GreedySolver {

    private static Map<Integer, Integer> memo = new HashMap<>();

    private static Box bestBox;
    private static int[] bestGoal;

    public static List<int[]> getAutoMovePath(GameBoard board) {

        List<Box> boxes = board.getBoxes();
        List<int[]> goals = board.getGoals();

        if (boxes.isEmpty() || goals.isEmpty())
            return null;

        memo.clear();

        // BACKTRACKING + DP
        backtrackAssign(boxes, goals, 0);

        if (bestBox == null)
            return null;

        return Graph.bfsPath(
                board,
                bestBox.getX(),
                bestBox.getY(),
                bestGoal[0],
                bestGoal[1]
        );
    }

    // =========================
    // Backtracking + DP
    // =========================
    private static int backtrackAssign(List<Box> boxes,
                                       List<int[]> goals,
                                       int mask) {

        if (mask == (1 << goals.size()) - 1)
            return 0;

        if (memo.containsKey(mask))
            return memo.get(mask);

        int boxIndex = Integer.bitCount(mask);

        int bestCost = Integer.MAX_VALUE;

        for (int i = 0; i < goals.size(); i++) {

            if ((mask & (1 << i)) == 0) {

                Box b = boxes.get(boxIndex);
                int[] g = goals.get(i);

                int dist =
                        Math.abs(b.getX() - g[0]) +
                        Math.abs(b.getY() - g[1]);

                int cost =
                        dist + backtrackAssign(
                                boxes,
                                goals,
                                mask | (1 << i)
                        );

                if (cost < bestCost) {

                    bestCost = cost;

                    if (boxIndex == 0) {
                        bestBox = b;
                        bestGoal = g;
                    }
                }
            }
        }

        memo.put(mask, bestCost);
        return bestCost;
    }
}