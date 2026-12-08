class Solution {
    public boolean isPalindrome(int x) {
        int rev=0;
        int num=0;
        String s;
        String s1;
        String minus = "-";
        if(x<0){
            num=x*-1;
            s1 = Integer.toString(num);
            s =minus.concat(s1);
        }
        else{
            num=x;
            s=Integer.toString(num);
        }
        int n=num;
        while(n>0){
            int r = n%10;
            rev = rev*10+r;
            n=n/10;
        }
        String reversed = Integer.toString(rev);
        String revv;
        if(x<0){
            revv = reversed.concat(minus);
        }
        else{
            revv = reversed;
        }
        if(revv.equals(s)){
            return true;
        }
        else{
            return false;
        }


    }
}