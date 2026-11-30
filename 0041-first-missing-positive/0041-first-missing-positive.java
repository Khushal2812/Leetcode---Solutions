class Solution {
    public int firstMissingPositive(int[] nums) {
     HashMap<Integer,Integer> map = new HashMap<>();
     for(int i : nums){
        map.put(i,map.getOrDefault(i,0)+1);
     }
     int missing = 1;
     while(map.containsKey(missing)){
        missing++;
     }
     return missing;   
    }
}