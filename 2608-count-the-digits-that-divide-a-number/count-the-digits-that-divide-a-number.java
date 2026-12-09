class Solution {
    public int countDigits(int num) {
        int n=Integer.toString(num).length();
        int rev=0;
        int r=0;
        int i=0;
        int num1 = num;
        int arr[] = new int[n];
        while(num>0){
            r=num%10;
            rev = rev*10+r;
            num=num/10;
            arr[i] = r;
            i++;
        }
        int count=0;
        for(int j=0;j<n;j++){
            if(num1%arr[j]==0) count++;
        }
        return count;
    }
}