public class Search_Insertion_35 {
    class Solution {
    public int searchInsert(int[] nums, int target) {
        int i;
        for(i=0 ; i<nums.length ; i++){
            if(nums[i] >= target){
                return i;
            }
        }
        return nums.length; //if any no. in array is not equal to the target then it will get inserted at the last position.
    }
}
}
