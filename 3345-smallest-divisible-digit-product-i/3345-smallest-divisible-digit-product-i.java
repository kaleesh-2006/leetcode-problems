class Solution {
    int prdct(int n){
        int p=1;
        while(n>0){
            p*=(n%10);
            n/=10;
        }
        return p;
    }
    public int smallestNumber(int n, int t) {
        int ans=-1;
        for(int i=n;i<101;i++){
            if(prdct(i)%t==0){
                ans=i;
                break;
            }
        }
        return ans;
    }
}