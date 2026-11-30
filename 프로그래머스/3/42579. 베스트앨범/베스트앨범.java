import java.util.*;

class Solution {
    public int[] solution(String[] genres, int[] plays) {
        Map<String, Integer> totals = new HashMap<>();
        Map<String, List<Integer>> indexOfPlays = new HashMap<>();
        
        for (int i = 0; i < genres.length; i++) {
            String genre = genres[i];
            int play = plays[i];
            
            totals.put(genre, totals.getOrDefault(genre, 0) + play);
            List<Integer> index = indexOfPlays.getOrDefault(genre, new ArrayList<>());
            index.add(i);
            indexOfPlays.put(genre, index);
        }
        
        Map<Integer, List<Integer>> answers = new TreeMap<>(Comparator.reverseOrder());
        for (String genre : totals.keySet()) {
            Integer total = totals.get(genre);
            List<Integer> index = indexOfPlays.get(genre);
            index.sort((a, b) -> {
                if (plays[a] == plays[b]) {
                    return Integer.compare(a, b);
                }
                return Integer.compare(plays[b], plays[a]);
            });
            answers.put(total, index);
        }
        
        List<Integer> answer = new ArrayList<>();
        for (List<Integer> index : answers.values()) {
            int count = Math.min(2, index.size());
            for (int i = 0; i < count; i++) {
                answer.add(index.get(i));
            }
        }
        
        return answer.stream()
            .mapToInt(Integer::intValue)
            .toArray();
    }
}