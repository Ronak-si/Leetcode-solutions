class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while (x < 70 && t >= fastRate) {
            t -= fastRate;
            x++;
        }
        while (x < 100 && t >= slowRate) {
            t -= slowRate;
            x++;
        }

        return x;
    }
}