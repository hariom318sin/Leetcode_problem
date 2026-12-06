class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> list=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            int ab=Math.abs(nums[i]);
            int position=ab-1;
           if(nums[position]>0){
             nums[position]=-nums[position];
           }
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
              list.add(i+1);
            }
        }
        return list;
    }
}