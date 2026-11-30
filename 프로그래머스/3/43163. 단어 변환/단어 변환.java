import java.util.*;

class Solution {
    public int solution(String begin, String target, String[] words) {
        if (begin.equals(target)) {
            return 0;
        }
        
        Map<String, Integer> dist = new HashMap<>();
        Deque<String> queue = new ArrayDeque<>();
        queue.offer(begin);        
        for (String word : words) {
            dist.put(word, 0);
        }
        dist.put(begin, 1);

        
        while (!queue.isEmpty()) {
            String cur = queue.poll();
            
            if (cur.equals(target)) {
                return dist.get(cur) - 1;
            }
            
            for (String next : words) {
                if (checkDiff(next, cur) && 
                    (dist.get(next) == 0 || dist.get(next) > dist.get(cur) + 1)) {
                    queue.offer(next);
                    dist.put(next, dist.get(cur) + 1);
                }
            }
        }
        
        return 0;
    }
    
    private boolean checkDiff(String a, String b) {
        int diff = 0;
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i)) diff++;
        }
        return diff == 1;
    }
}
