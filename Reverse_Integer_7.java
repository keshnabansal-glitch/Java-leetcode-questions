public class Reverse_Integer_7 {
    class Solution {
    public int reverse(int x) {
        int remainder;
        long reverseNum=0;
        while(x!=0){
            remainder = x%10;
            reverseNum = reverseNum * 10 + remainder;
            x = x/10;
        }
        if (reverseNum > Integer.MAX_VALUE || reverseNum < Integer.MIN_VALUE) {
                return 0;
        }
        return (int) reverseNum;
    }
 }
}
