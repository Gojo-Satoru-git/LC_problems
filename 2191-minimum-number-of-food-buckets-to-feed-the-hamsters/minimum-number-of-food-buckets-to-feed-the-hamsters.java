class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        StringBuilder sb = new StringBuilder(hamsters);
        int res = 0;
        for (int i = 0; i < n; i++) {
            if (sb.charAt(i) != 'H') continue;
            if (i > 0 && sb.charAt(i - 1) == 'B') continue;
            if (i + 1 < n && sb.charAt(i + 1) == '.') {
                sb.setCharAt(i + 1, 'B');
                res++;
            }
            else if (i > 0 && sb.charAt(i - 1) == '.') {
                sb.setCharAt(i - 1, 'B');
                res++;
            }
            else {
                return -1;
            }
        }
        return res;
    }
}