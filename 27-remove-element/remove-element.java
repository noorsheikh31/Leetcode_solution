class Solution {
    public int removeElement(int[] nums, int val) {
        // if(nums.length==1 && nums[0]==val)return 0;
        int i=0;
        int j=nums.length-1;
        int count=0;
        while(i<=j){
            while(i<nums.length && nums[i]!=val){
                i++;
                count++;
            }
            while(j>=0 && nums[j]==val)j--;
            if(i<j){
                int temp=nums[j];
                nums[j]=nums[i];
                nums[i]=temp;
                i++;
                j--;
                count++;
            }
        }
        return count;
        // int i=nums.length-1;
        // int last=0;
        // int count=0;
        // while(i>=0){
        //     if(last==0 && nums[i]==val){
        //         i--;
        //     }else if(nums[i]==val && last!=0){
        //         int temp=nums[i];
        //         nums[i]=nums[last];
        //         nums[last]=nums[i];
        //         last--;
        //         i--;
        
                
                
        //     }else if(nums[i]!=val){
        //             last=Math.max(last,i);
        //             count++;
        //             i--;
        //     }
        // }
        // return count;
        
    }
}