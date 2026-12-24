class Solution {
    public int leastInterval(char[] tasks, int n) {
        if (n == 0) return tasks.length;
        int[] freq = new int[26];
        int[] lastScheduled = new int[26];
        for (char ch : tasks) {
            freq[ch - 'A']++;
        }
        int res = 0;
        int remaining = tasks.length;
        while (remaining > 0) {
            int selected = -1;
            for (int i = 0; i < 26; i++) {
                if (freq[i] > 0 &&
                    (lastScheduled[i] == 0 || res + 1 - lastScheduled[i] > n)) {

                    if (selected == -1 || freq[i] > freq[selected]) {
                        selected = i;
                    }
                }
            }
            ++res;
            if (selected != -1) {
                freq[selected]--;
                lastScheduled[selected] = res;
                remaining--;
            }
        }
        return res;
    }
}