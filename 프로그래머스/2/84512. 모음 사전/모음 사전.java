import java.util.*;

class Solution {
    
    private static final String[] aeiou = {"A", "E", "I", "O", "U"};
    
    private List<String> dictionary = new ArrayList<>();
    
    public int solution(String word) {
        generate("");
        
        dictionary.sort((a, b) -> a.compareTo(b));
        
        return dictionary.indexOf(word);
    }
    
    private void generate(String word) {
        if (word.length() <= 5) {
            dictionary.add(word);
        } else {
            return;
        }
        
        for (int i = 0; i < 5; i++) {
            generate(word + aeiou[i]);
        }
    }
}