class Solution {
    public int[] singleNumber(int[] nums) {
        int[] arr = new int[2];
        int index = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i : nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        for(int i : map.keySet()){
            if(map.get(i)==1){
                arr[index++] = i;
            }
        }
        return arr;
    }
}