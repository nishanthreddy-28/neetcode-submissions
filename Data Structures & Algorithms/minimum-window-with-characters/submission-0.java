
class Solution {
    public String minWindow(String s, String t) {
        if (s.length() < t.length()) return "";

        int[] freq = new int[128];

        for (int i = 0; i < t.length(); i++) {
            freq[t.charAt(i)]++;
        }

        int formed = 0;

        for (int i = 0; i < 128; i++) {
            if (freq[i] != 0) {
                formed++;
            }
        }

        int left = 0;
        int[] sfreq = new int[128];
        int form = 0;

        int minLen = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            sfreq[ch]++;

            if (freq[ch] != 0 && sfreq[ch] == freq[ch]) {
                form++;
            }

            while (form == formed) {

                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    start = left;
                }

                char leftChar = s.charAt(left);
                sfreq[leftChar]--;

                if (freq[leftChar] != 0 &&
                    sfreq[leftChar] < freq[leftChar]) {
                    form--;
                }

                left++;
            }
        }

        if (minLen == Integer.MAX_VALUE) return "";

        return s.substring(start, start + minLen);
    }
}
