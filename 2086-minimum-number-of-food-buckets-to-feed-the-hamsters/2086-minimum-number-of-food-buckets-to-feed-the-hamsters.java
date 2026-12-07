class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int n = arr.length;
        int ans = 0;

        for (int i = 0; i < n; i++) {

            if (arr[i] == 'H') {

                // House already has a bucket on left
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }

                // Prefer placing bucket on right
                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    ans++;
                }

                // Otherwise place bucket on left
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    ans++;
                }

                // No possible position
                else {
                    return -1;
                }
            }
        }

        return ans;
    }
}