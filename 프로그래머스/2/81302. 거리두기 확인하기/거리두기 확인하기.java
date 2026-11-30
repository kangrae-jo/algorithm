import java.util.*;

class Solution {
    private static final char PERSON = 'P';
    private static final char WALL = 'X';
    private static final char EMPTY = 'O';
    
    private static final int N = 5;
    private static final int[][] OFFSET = { {1, 0}, {0, 1}, {-1, 0}, {0, -1} };
    
    public int[] solution(String[][] places) {
        int[] answer = new int[N];
        for (int i = 0; i < N; i++) {
            String[] place = places[i];
            if (check(place)) {
                answer[i] = 1;
            } else {
                answer[i] = 0;
            }
        }
        
        return answer;
    }
    
    private boolean check(String[] board) {
        for (int y = 0; y < N; y++) {
            for (int x = 0; x < N; x++) {
                if (board[y].charAt(x) == PERSON) {
                    boolean close = isClose(board, y, x);
                    if (close) {
                        return false;
                    }
                }
            }
        }
        
        return true;
    }
    
    private boolean isClose(String[] board, int y, int x) {
    boolean[][] visited = new boolean[N][N];
        Deque<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{y, x});
        visited[y][x] = true;
        
        int depth = 0;
        while (!q.isEmpty() && depth++ < 3) {
            int size = q.size();
            while (size-- > 0) {
                int[] cur = q.poll();
                int cY = cur[0];
                int cX = cur[1];
                
                if (!(cY == y && cX == x) && board[cY].charAt(cX) == PERSON) {
                    return true;
                }
            
                for (int dir = 0; dir < 4; dir++) {
                    int nY = cY + OFFSET[dir][0];
                    int nX = cX + OFFSET[dir][1];
                    if (isIn(nY, nX) && !visited[nY][nX] && board[nY].charAt(nX) != WALL) {
                        q.offer(new int[]{nY, nX});
                        visited[nY][nX] = true;
                    }
                }
            }
        }
        
        return false;
    }
    
    private boolean isIn(int y, int x) {
        return 0 <= y && y < N && 0 <= x && x < N;
    }
}
