class Solution {
    int sum = 0;
    public int fib(int n) {
        if (n==0){
            sum = 0;
        }
        else if (n==1){
            sum = 1;
        }
        else{
            sum = fib(n-1)+fib(n-2);
        }
        return sum;
    }
}