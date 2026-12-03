class Solution {
    public List<String> commonChars(String[] words) {
       List<String> result = new ArrayList<>();
        int[] minFreq = new int[26];
    
        for (char ch : words[0].toCharArray()) {
            minFreq[ch - 'a']++;
        }
    
        for (int i = 1; i < words.length; i++) {
            int[] currFreq = new int[26];
            for (char ch : words[i].toCharArray()) {
            currFreq[ch - 'a']++;
            }
            for (int j = 0; j < 26; j++) {
            minFreq[j] = Math.min(minFreq[j], currFreq[j]);
            }
        }
    
        for (int j = 0; j < 26; j++) {
            while (minFreq[j] > 0) {
             result.add(String.valueOf((char) ('a' + j)));
             minFreq[j]--;
            }
        }
    
    return result;
    }
}