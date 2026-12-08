class Solution {
    public boolean isPalindrome(int x) {
        int rev=0;
        if(x<0){
            return false;
        }
        int num = x;
        while(x>0){
            int r = x%10;
            rev = rev*10+r;
            x=x/10;
        }
        if(num==rev){
            return true;
        }
        else{
            return false;
        }
    }
}