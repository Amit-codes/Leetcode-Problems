class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int totalTime = 0;

        while (x < 100) {
            int requiredTime = 0;
            if (x < 70)
                requiredTime = fastRate;
            else
                requiredTime = slowRate;
            if(totalTime+requiredTime>t) break;
            totalTime+=requiredTime;
            x++;
        }
        return x;
    }
}