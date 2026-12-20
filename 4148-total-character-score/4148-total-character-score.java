class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] freq = new int[26];

        for (int i = 0; i < word.length(); i++) {
            freq[word.charAt(i) - 'a']++;
        }

        int score = 0;

        for (int i = 0; i < chars.length(); i++) {
            int count = freq[chars.charAt(i) - 'a'];
            score += Math.min(count, limits[i]);
        }

        return score;
    }
}