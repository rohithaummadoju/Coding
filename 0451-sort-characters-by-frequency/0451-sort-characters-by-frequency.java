import java.util.*;
class Solution {
    public String frequencySort(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        List<Character> ans = new ArrayList<>(map.keySet());
        Collections.sort(ans, (a, b) -> {
            return map.get(b) - map.get(a);
        });
        StringBuilder sb = new StringBuilder();
        for (char c : ans) {
            for (int i = 0; i < map.get(c); i++) {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}