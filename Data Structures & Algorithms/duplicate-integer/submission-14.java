class Solution {
    public boolean hasDuplicate(int[] nums) {
for (int i = 0; i<nums.length; i++){
    for (int k = 0; k<nums.length; k++){
        if (i!=k && nums[k]==nums[i]){
            return true;
        }
    }
}
return false;
    }
    
}