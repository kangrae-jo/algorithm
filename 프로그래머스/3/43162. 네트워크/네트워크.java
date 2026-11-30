import java.util.*;

class Solution {
    public int solution(int n, int[][] computers) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        
        for (int i = 0; i < computers.length; i++) {
            for (int j = 0; j < computers[i].length; j++) {
                if (i != j && computers[i][j] == 1) {
                    graph.get(i).add(j);
                }
            }
        }
        
        int answer = 0;
        boolean[] visited = new boolean[n];
        Arrays.fill(visited, false);
        
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                bfs(i, graph, visited);
                answer++;
            }
        }
        
        return answer;
    }
    
    private void bfs(int start, List<List<Integer>> graph, boolean[] visited) {
        Deque<Integer> queue = new ArrayDeque<>();
        queue.offer(start);
        visited[start] = true;
        
        while (!queue.isEmpty()) {
            int cur = queue.poll();
            
            for (int next : graph.get(cur)) {
                if (visited[next]) continue;
                queue.offer(next);
                visited[next] = true;
            }
        }
    }
}
