class Solution {
    public boolean canAliceWin(int n) {
        int steps= (int) (21-Math.sqrt(441-8*n))/2;

        return steps%2==1;
    }
}

