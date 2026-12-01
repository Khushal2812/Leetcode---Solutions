class Solution {
    long gcd(long a,long b){
        if(b==0)
        return a;
        return gcd(b,a%b);
    }
    long lcm(long a,long b){
        return a*b/gcd(a,b);
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        long left = 1;
        long right = 2000000000L;
        while(left<right){
            long mid = left + (right-left)/2;
            long count = mid/a+mid/b+mid/c-mid/lcm(a,b)-mid/lcm(b,c)-mid/lcm(a,c)+mid/lcm(lcm(a,b),c);
            if(count>=n)
            right = mid;
            else
            left = mid+1;
        }
        return (int) left;
    }
}