class Solution {
    public boolean isDigitorialPermutation(int n) {
        int sum=calc(n);
        char[] c1=String.valueOf(n).toCharArray();
        char[] c2=String.valueOf(sum).toCharArray();
        if(c1.length!=c2.length) return false;
        Arrays.sort(c1);
        Arrays.sort(c2);
        return Arrays.equals(c1,c2);
 
     }
    private int fact(int n){
        if(n==0 || n==1) return 1;
        return n*fact(n-1);
    }
    private int calc(int n){
     if(n==0) return 0;
     int d=n%10;
     return fact(d) + calc(n/10);
    }
}