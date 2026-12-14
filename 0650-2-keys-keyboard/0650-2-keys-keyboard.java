class Solution {
    public int minSteps(int n) {
        if(n==1) return 0;
        if(n==2) return 2;
        

        return ops(2,n,1)+2;

    }
    int ops(int i,int n,int c){
        if(i==n) return 0;
        if (i > n) return 10000;

        int copy=10000;
        if (i != c) {
            copy = 1 + ops(i, n, i);
        }

        int paste=1+ops(i+c,n,c);
        return Math.min(copy,paste);
    }
}