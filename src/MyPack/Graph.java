package MyPack;

import java.util.*;

public class Graph {

    public static List<int[]> bfsPath(GameBoard board,
                                      int sx, int sy,
                                      int tx, int ty) {

        boolean[][] visited =
                new boolean[board.getRows()][board.getCols()];

        int[][][] parent =
                new int[board.getRows()][board.getCols()][2];

        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{sx, sy});
        visited[sx][sy] = true;

        int[] dx = {-1,1,0,0};
        int[] dy = {0,0,-1,1};

        while(!q.isEmpty()) {

            int[] cur = q.poll();

            if(cur[0]==tx && cur[1]==ty)
                break;

            for(int i=0;i<4;i++) {

                int nx = cur[0] + dx[i];
                int ny = cur[1] + dy[i];

                if(nx<0 || ny<0 ||
                   nx>=board.getRows() ||
                   ny>=board.getCols())
                    continue;

                char cell = board.getCell(nx,ny);

                if(!visited[nx][ny] &&
                   cell!='#' &&
                   cell!='$' &&
                   cell!='+') {

                    visited[nx][ny] = true;
                    parent[nx][ny][0] = cur[0];
                    parent[nx][ny][1] = cur[1];

                    q.add(new int[]{nx,ny});
                }
            }
        }

        if(!visited[tx][ty])
            return new ArrayList<>();

        List<int[]> path = new ArrayList<>();

        int cx = tx;
        int cy = ty;

        while(!(cx==sx && cy==sy)) {

            path.add(0,new int[]{cx,cy});

            int px = parent[cx][cy][0];
            int py = parent[cx][cy][1];

            cx = px;
            cy = py;
        }

        return path;
    }
}