class Solution {
    public int singleNumber(int[] nums) {
          int ans = 0;

    for (int i = 0; i < 32; ++i) {
      int sum = 0;
      for (final int num : nums)
        sum += num >> i & 1;
      sum %= 3;
      ans |= sum << i;
    }

    return ans;
        // Map<Integer,Integer> map=new HashMap<>();
        // for(int i=0;i<nums.length;i++){
        //     map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        // }
        // Set<Integer> set=map.keySet();
        // for(int i:set){
        //     if(map.get(i)==1){
        //         return i;
        //     }
        // }
        // return -1;
    }
}