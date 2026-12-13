class Solution {
public int trap(int[] height) {
    int n = height.length, sum = 0, L = 0;
    while (L < n - 1) {
        int R = L + 1, best = R;
        while (R < n && height[R] < height[L]) {
            if (height[R] > height[best]) best = R;
            R++;
        }
        int wall = (R < n) ? R : best;
        int level = Math.min(height[L], height[wall]);
        for (int i = L + 1; i < wall; i++) sum += level - height[i];
        L = wall;
    }
    return sum;
}
}
