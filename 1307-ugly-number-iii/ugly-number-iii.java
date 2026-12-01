class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        
        long l=1;
        long r=2000000000L;

        
        long ab=lcm(a,b);
        long ac=lcm(a,c);
        long bc=lcm(b,c);
        long abc=lcm(ab,c);

        while(l<r){
            long  mid=l+(r-l)/2;

            long  count=mid/a+mid/b+mid/c-mid/ac-mid/ab-mid/bc+mid/abc;

            if(count>=n){
                r=mid;
            }
            else l=mid+1;
        }

        return (int) l;
    }
// LCM(a,b)*gcd(a,b)=a*b
// lcm(a,b)=(a*b)/gcd(a,d);

    long lcm(long a,long b){
        return (a/gcd(a,b))*b;
    }
    long gcd(long a,long b){
        while(b!=0){
            long temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
}