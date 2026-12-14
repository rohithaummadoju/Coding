class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int c:nums){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        List<Integer> ans=new ArrayList<>(map.keySet());
        Collections.sort(ans,(a,b)->{
            if(!map.get(a).equals(map.get(b))){
                return map.get(b)-map.get(a);
            }
            return Integer.compare(a,b);
        });
        return ans.get(0);
    }
}