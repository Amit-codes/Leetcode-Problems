class Solution {
    public int longestWPI(int[] hours) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int prefixSum=0;
        int maxLen=0;

        for(int i=0;i<hours.length;i++){
            if(hours[i]>8){
                prefixSum+=1;
            }
            else
                prefixSum+=-1;
            
            if(prefixSum>0){
                maxLen=i+1;
            }
            if(!map.containsKey(prefixSum)){
                map.put(prefixSum,i);
            }
            if(map.containsKey(prefixSum-1)){
                int len=i-map.get(prefixSum-1);
                maxLen=Math.max(maxLen,len);
            }
        }
        return maxLen;        
    }
}