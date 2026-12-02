class Solution {
    public int characterReplacement(String s, int k) {

        int left = 0;
        int maxFreq = 0;
        int maxLength = 0;

        int[] freq = new int[26];

        for (int right = 0; right < s.length(); right++) {

            // 1. Expand window
            char ch = s.charAt(right);
            freq[ch - 'A']++;

            // 2. Update maximum frequency
            maxFreq = Math.max(maxFreq, freq[ch - 'A']);

            // 3. Shrink if window is invalid
            while ((right - left + 1) - maxFreq > k) {

                freq[s.charAt(left) - 'A']--;
                left++;
            }

            // 4. Update answer
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}