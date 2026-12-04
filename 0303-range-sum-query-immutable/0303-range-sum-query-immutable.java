class NumArray {
       int[] newarray;
    public NumArray(int[] nums) {
         newarray=new int[nums.length];
        newarray[0]=nums[0];
        for(int i=1;i<nums.length;i++){
           newarray[i]=newarray[i-1]+nums[i];
        }
        
    }
    
    public int sumRange(int left, int right) {
        if(left==0){
            return newarray[right];
        }

        return newarray[right]-newarray[left-1];
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */