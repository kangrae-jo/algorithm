import java.util.*;
    
class Solution {
    public int[] solution(String[] genres, int[] plays) {
        Map<String, Integer> totals = new HashMap<>();
        Map<String, List<Integer>> indexOfPlays = new HashMap<>();
        
        int n = genres.length;
        for (int i = 0; i < n; i++) {
            totals.put(genres[i], totals.getOrDefault(genres[i], 0) + plays[i]);
            indexOfPlays.computeIfAbsent(genres[i], key -> new ArrayList<>())
                .add(i);
        }
        
        Map<Integer, List<Integer>> answers = new TreeMap<>(Comparator.reverseOrder());
        for (String genre : totals.keySet()) {
            Integer total = totals.get(genre);
            List<Integer> indexOfPlay = indexOfPlays.get(genre);
            indexOfPlay.sort((a, b) -> {
                if (plays[a] != plays[b]) {
                    return Integer.compare(plays[b], plays[a]);
                }
                return Integer.compare(a, b);
            });
            
            answers.put(total, indexOfPlay);
        }
        
        List<Integer> answer = new ArrayList<>();
        for (List<Integer> index : answers.values()) {
            for (int i = 0; i < 2 && i < index.size(); i++) {
                answer.add(index.get(i));
            }
        }
        
        return answer.stream()
            .mapToInt(Integer::intValue)
            .toArray();
    }
}
