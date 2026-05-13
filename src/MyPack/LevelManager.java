package MyPack;

import java.util.*;

public class LevelManager {

    private static int unlockedLevel = 1;
    private static final List<char[][]> levels = new ArrayList<>();

    static {

        // 🔹 LEVEL 1 (1 Box, 1 Goal – Easy)
        levels.add(new char[][]{
                "############".toCharArray(),
                "#@         #".toCharArray(),
                "#     $    #".toCharArray(),
                "#          #".toCharArray(),
                "#     .    #".toCharArray(),
                "#          #".toCharArray(),
                "#          #".toCharArray(),
                "#          #".toCharArray(),
                "#          #".toCharArray(),
                "############".toCharArray()
        });

        // 🔹 LEVEL 2 (2 Boxes, 2 Goals)
        levels.add(new char[][]{
                "############".toCharArray(),
                "#@     $   #".toCharArray(),
                "#    ###    #".substring(0,12).toCharArray(),
                "#       $   #".toCharArray(),
                "#    ###    #".substring(0,12).toCharArray(),
                "#     .   . #".toCharArray(),
                "#            #".substring(0,12).toCharArray(),
                "#            #".substring(0,12).toCharArray(),
                "#            #".substring(0,12).toCharArray(),
                "############".toCharArray()
        });

        // 🔹 LEVEL 3 (2 Boxes, Narrow Paths)
        levels.add(new char[][]{
                "############".toCharArray(),
                "#@     #   #".toCharArray(),
                "#  $   #   #".toCharArray(),
                "#      #   #".toCharArray(),
                "#  ####### #".toCharArray(),
                "#      #   #".toCharArray(),
                "#  $   #   #".toCharArray(),
                "#      .   #".toCharArray(),
                "#      .   #".toCharArray(),
                "############".toCharArray()
        });

        // 🔹 LEVEL 4 (3 Boxes, Strategic)
        levels.add(new char[][]{
                "############".toCharArray(),
                "#@     #   #".toCharArray(),
                "#  $    $  #".toCharArray(),
                "#    ###    #".substring(0,12).toCharArray(),
                "#      #    #".substring(0,12).toCharArray(),
                "#  $    #    #".substring(0,12).toCharArray(),
                "#      ###   #".substring(0,12).toCharArray(),
                "#   .    .   #".toCharArray(),
                "#        .   #".toCharArray(),
                "############".toCharArray()
        });

        // 🔹 LEVEL 5 (3 Boxes, Tight Maze)
        levels.add(new char[][]{
                "############".toCharArray(),
                "#@    ###  #".toCharArray(),
                "#  $   #    #".substring(0,12).toCharArray(),
                "#  ### # $  #".toCharArray(),
                "#      #    #".toCharArray(),
                "#  ### #    #".toCharArray(),
                "#      # $  #".toCharArray(),
                "#  .      . #".toCharArray(),
                "#        .   #".substring(0,12).toCharArray(),
                "############".toCharArray()
        });

        // 🔹 LEVEL 6 (4 Boxes – Hard)
        levels.add(new char[][]{
                "############".toCharArray(),
                "#@     #   #".toCharArray(),
                "#  $   # $  #".toCharArray(),
                "#  ### #     #".substring(0,12).toCharArray(),
                "#      ###   #".substring(0,12).toCharArray(),
                "#  $   #  $  #".toCharArray(),
                "#  ### #      #".substring(0,12).toCharArray(),
                "#   .    .    #".substring(0,12).toCharArray(),
                "#   .    .    #".substring(0,12).toCharArray(),
                "############".toCharArray()
        });
    }

    public static char[][] getLevel(int level) {
        return levels.get(level - 1);
    }

    public static boolean isUnlocked(int level) {
        return level <= unlockedLevel;
    }

    public static void unlockNext(int level) {
        if (level == unlockedLevel && unlockedLevel < levels.size())
            unlockedLevel++;
    }

    public static int getTotalLevels() {
        return levels.size();
    }
}