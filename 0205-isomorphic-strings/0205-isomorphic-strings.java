class Solution {
    public boolean isIsomorphic(String s, String t) {
        HashMap<Character,Character> h1=new HashMap<>();
        HashSet<Character> h2=new HashSet<>();
        for(int i=0;i<s.length();i++){
            char a=s.charAt(i);
            char b=t.charAt(i);
            if(h1.containsKey(a)){
                if(h1.get(a)!=b){
                    return false;
                }
            }
            else{
                if(h2.contains(b)){
                    return false;
                }
                h1.put(a,b);
                h2.add(b);
            }
        }
        return true;
    }
}