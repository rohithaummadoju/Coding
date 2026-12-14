class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        HashMap<Character,Integer> h1=new HashMap<>();
        HashMap<Character,Integer> h2=new HashMap<>();
        for(char c:s.toCharArray()){
            h1.put(c,h1.getOrDefault(c,0)+1);
        }
        for(char c:t.toCharArray()){
            h2.put(c,h2.getOrDefault(c,0)+1);
        }
        for(Map.Entry<Character,Integer> e:h1.entrySet()){
            char key=e.getKey();
            int val=e.getValue();
            if(!h2.containsKey(key)||h2.get(key)!=val){
                return false;
            }
        }
        return true;
    }
}