class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> hash = new HashSet<>();
        for(int i = 0 ; i < nums.length ; i++){
            int current_number = nums[i];
            if(hash.contains(current_number) == false){ // no match
                hash.add(nums[i]);
            }else{return true;}
        }
        return false;
    }
}

