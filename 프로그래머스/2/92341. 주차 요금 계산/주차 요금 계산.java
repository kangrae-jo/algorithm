import java.util.*;
import java.time.*;
import java.time.format.*;

class Solution {    
    public int[] solution(int[] fees, String[] records) {
        // 차량별 머문 시간 저장
        // 공식에 맞게 계산 (차량 번호가 작은 자동차부터 청구)
        
        // {차량 번호, 들어온 시각}
        Map<String, LocalTime> times = new HashMap<>();
        // {차량 번호, 기간(분)}
        TreeMap<String, Duration> durations = new TreeMap<>();
        
        for (String record : records) {
            String[] parts = record.split(" ");
            LocalTime time = LocalTime.parse(parts[0]);
            String car = parts[1];
            String inOut = parts[2];
            
            if (inOut.equals("IN")) {
                times.put(car, time);
            } else {
                LocalTime in = times.get(car);
                Duration stay = Duration.between(in, time);
                durations.put(
                    car,
                    durations.getOrDefault(car, Duration.ZERO).plus(stay)
                );
                times.remove(car);
            }
        }
        for (String car : times.keySet()) {
            LocalTime time = LocalTime.parse("23:59");
            LocalTime in = times.get(car);
            
            Duration stay = Duration.between(in, time);
            durations.put(
                car,
                durations.getOrDefault(car, Duration.ZERO).plus(stay)
            );
        }
    
        List<Integer> answer = new ArrayList<>();
        for (Duration duration : durations.values()) {
            // 기본 요금 + ceil((기간 - 기본시간) / 단위 시간) * 단위 요금
            long extra = Math.max(0L, duration.toMinutes() - fees[0]);
            int fee = fees[1] + fees[3] * (int) Math.ceil(extra / (double) fees[2]);
            answer.add(fee);
        }
        
        return answer.stream()
            .mapToInt(Integer::intValue)
            .toArray();
    }
}