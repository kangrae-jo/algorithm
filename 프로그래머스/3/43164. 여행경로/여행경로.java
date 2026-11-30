import java.util.*;

class Solution {
    public String[] solution(String[][] tickets) {
        Map<String, PriorityQueue<String>> graph = new HashMap<>();
        for (String[] ticket : tickets) {
            graph.computeIfAbsent(ticket[0], key -> new PriorityQueue<>()).offer(ticket[1]);
        }
        
        Deque<String> stack = new ArrayDeque<>();
        Deque<String> path = new ArrayDeque<>();
        stack.push("ICN");
        
        while (!stack.isEmpty()) {
            String cur = stack.peek();
            PriorityQueue<String> nexts = graph.get(cur);
            
            if (nexts != null && !nexts.isEmpty()) {
                stack.push(nexts.poll());
            } else {
                path.push(stack.pop());
            }
        }
        
        return path.toArray(new String[0]);
    }
}