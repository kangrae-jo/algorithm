import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;

class Solution {
    public int[] solution(String today, String[] terms, String[] privacies) {
        // 1) 개인 정보 + 유효기간
        // 2) 오늘과 날짜 비교
        
        Map<String, String> termMap = new HashMap<>();
        Map<String, Integer> privaciesMap = new HashMap<>();
        
        for (String term : terms) {
            String[] typeAndTerm = term.split(" ");
            termMap.put(typeAndTerm[0], typeAndTerm[1]);
        }
        
        int n = privacies.length;
        List<Integer> answer = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String[] dateAndType = privacies[i].split(" ");
            String date = dateAndType[0];
            String type = dateAndType[1];
            String term = termMap.get(type);
            
            // privacies[i] + term >= today 면 
            if (isOver(date, term, today)) {
                answer.add(i + 1);
            }
        }
        
        return answer.stream()
            .mapToInt(Integer::intValue)
            .toArray();
    }
    
    private boolean isOver(String privacy, String term, String today) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy.MM.dd");
        LocalDate privacyDate = LocalDate.parse(privacy, formatter);
        LocalDate todayDate = LocalDate.parse(today, formatter);

        return !privacyDate.plusMonths(Integer.valueOf(term)).isAfter(todayDate);       
    }
}