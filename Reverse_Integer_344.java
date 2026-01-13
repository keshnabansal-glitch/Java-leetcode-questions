public class Reverse_Integer_344 {
    class Solution {
    public void reverseString(char[] s) {
        int j = 0;
        int i=s.length-1;
        char[] arr = new char[s.length];
        while(i>=0){
            arr[j]=s[i];
            j++;
            i--;
        }
        for(int k=0; k<s.length; k++){
            s[k]=arr[k];
        }
        //return s;
    }
}
}
