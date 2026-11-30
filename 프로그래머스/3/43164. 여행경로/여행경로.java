import java.util.*;

class Solution {
    public String[] solution(String[][] tickets) {
        Map<String, PriorityQueue<String>> graph = new HashMap<>();

        for (String[] ticket : tickets) {
            graph.computeIfAbsent(
                ticket[0], key -> new PriorityQueue<>()
            ).offer(ticket[1]);
        }

        Deque<String> stack = new ArrayDeque<>();
        List<String> answer = new ArrayList<>();
        stack.push("ICN");

        while (!stack.isEmpty()) {
            String cur = stack.peek();
            PriorityQueue<String> nexts = graph.get(cur);

            if (nexts != null && !nexts.isEmpty()) {
                // 항공권 하나를 사용하고 다음 공항으로 이동
                stack.push(nexts.poll());
            } else {
                // 더 이동할 수 없는 공항부터 경로 뒤쪽 확정
                answer.add(stack.pop());
            }
        }

        Collections.reverse(answer);
        return answer.toArray(new String[0]);
    }
}