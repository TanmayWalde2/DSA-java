class Solution {
    public boolean checkIfPangram(String sentence) {
        boolean[] b = new boolean[26];
        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);
            b[ch - 'a'] = true;
        }
        for (boolean letter : b) {
            if (!letter) {
                return false;
            }
        }
        return true;
    }
}