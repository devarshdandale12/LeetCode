class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0; i<nums.length; i++){

            int value = nums[i];

            if(set.contains(value)){
                return true;
            }

            set.add(value);

            if(set.size() > k){
                set.remove(nums[i-k]);
            }
        }
        return false;



    }
}