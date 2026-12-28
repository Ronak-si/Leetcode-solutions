class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        boolean[] vis = new boolean[n];
        int active = 0;

        for (int i = 0; i < n; i++) {
            active += diff[i];
            vis[i] = active > 0;
        }

        int ans = 0;

        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                ans++;

                int pos = Math.min(i + 1, n - 1);

                int l = Math.max(0, pos - 1);
                int r = Math.min(n - 1, pos + 1);

                for (int j = l; j <= r; j++) {
                    vis[j] = true;
                }
            }
        }

        return ans;
    }
}