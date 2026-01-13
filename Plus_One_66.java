public class Plus_One_66 {
    class Solution {
    public int[] plusOne(int[] digits) {
        int i;
        for(i=digits.length-1 ;i>=0; i--){
            if(digits[i]<9){
                digits[i]=digits[i]+1;
                return digits;
            }
            digits[i]=0; //if digit is 9, make it  0
        }

        // If we exit the loop, all digits were 9
        int [] result = new int[digits.length+1];
        result[0]=1;
        return result;
    }
}
}
