import java.util.*;

class Solution {
    public String[] solution(String[] records) {
        Map<String, String> behaviors = new LinkedHashMap<>();
        Map<String, String> names = new LinkedHashMap<>();
        
        for (String record : records) {
            String[] parts = record.split(" ");
            String behavior = parts[0];
            String uid = parts[1];
            
            if (behavior.equals("Leave")) {
                continue;
            }
            
            String name = parts[2];
            if (behavior.equals("Enter")) {
                names.put(uid, name);
            } else if (behavior.equals("Change")) {
                names.put(uid, name);
            }
        }
        
        List<String> answer = new ArrayList<>();
        for (String record : records) {
            String[] parts = record.split(" ");
            String behavior = parts[0];
            String uid = parts[1];
            
            if (behavior.equals("Change")) {
                continue;
            }
            
            String comment = names.get(uid) + "님이 ";
            if (behavior.equals("Leave")) {
                comment += "나갔습니다.";
            } else if (behavior.equals("Enter")) {
                comment += "들어왔습니다.";
            }
            answer.add(comment);
        }
        
        return answer.toArray(new String[0]);
    }
}
