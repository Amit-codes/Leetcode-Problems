class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> map=new HashMap<>();
        int n=nums.length;
        int m=operations.length;
        for(int i=0;i<n;i++){
            map.put(nums[i],i);
        }

        for(int i=0;i<m;i++){
            int oldValue=operations[i][0];
            int newValue=operations[i][1];

            int idx=map.get(oldValue);
            map.remove(oldValue);
            map.put(newValue,idx);

            nums[idx]=newValue;
        }
        return nums;
        
    }
}