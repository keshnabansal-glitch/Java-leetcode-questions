import java.util.Arrays;

public class Contains_Duplicates_217 { 
    class Solution {
        public boolean containsDuplicate(int[] nums) {
            int i;
            Arrays.sort(nums);
            for(i=0;i<nums.length-1;i++){
                if(nums[i]==nums[i+1]){
                    return true;
                }
            }
            return false;
        }
    }
}