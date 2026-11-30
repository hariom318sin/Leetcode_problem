class Solution {
    public int maxFrequencyElements(int[] nums) {
        
     HashMap<Integer,Integer> map=new HashMap<>();
       for(int num: nums){
        map.put(num,map.getOrDefault(num,0)+1);
       }

       int maxfre=-1;
       for(int i:map.keySet()){
             if(map.get(i)>maxfre){
                maxfre=map.get(i);
             }
       }
       int maxfeqEle=0;
       for(int i:map.keySet()){
        if(map.get(i)==maxfre){
            maxfeqEle=maxfeqEle+map.get(i);
        }
       }
       return maxfeqEle;

    }
}