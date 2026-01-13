public class Remove_Duplicate_from_Sorted_Array_26{
class Solution {
    public int removeDuplicates(int[] nums) {
        int i, k = 0;
        for(i=0; i<nums.length; i++){
            if(nums[i] != nums[k]){
                k++;
                nums[k]=nums[i];
            }
        }
        return k+1;
    }
}
}