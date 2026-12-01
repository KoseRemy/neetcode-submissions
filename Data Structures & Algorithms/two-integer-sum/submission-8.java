class Solution {
    public int[] twoSum(int[] nums, int target) {

        // Creates Hash Map Copy of nums[]
        HashMap<Integer, Integer> hash = new HashMap<>();
        for (int i = 0 ; i < nums.length ; i++ ) {
            hash.put(nums[i], i);
        }

        // Hash map look up for corresponding
        for (int i = 0 ; i < nums.length ; i++ ){
            Boolean correspondingExists = hash.containsKey(target - nums[i]);
            int corresponding = target - nums[i];
            
            if( correspondingExists && !(hash.get(corresponding) == i)){
                return new int[] {i,hash.get(target - nums[i])}; // return first valid match
            }
        }

        return null;
    }
}
