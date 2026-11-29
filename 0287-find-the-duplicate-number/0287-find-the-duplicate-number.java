class Solution {
    public int findDuplicate(int[] nums) {
     HashSet<Integer> set = new HashSet<>();
     int duplicate = 1;
     for(int i : nums){
        if(set.contains(i)){
            duplicate = i;
        }
        set.add(i);
     }   
     return duplicate;
    }
}