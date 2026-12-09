class Solution {
    public String longestCommonPrefix(String[] strs) {
        int i = 0;
        StringBuilder sb = new StringBuilder();

        while (true) {
            char curr = ' ';
            for (String str : strs) {
                if (i >= str.length() || curr != ' ' && str.charAt(i) != curr) {
                    return sb.toString();
                } else if (curr == ' ') {
                    curr = str.charAt(i);
                }
            }
            // Every string will have the same character at that index
            // so just add the character from the first one cuz it works lol
            sb.append(strs[0].charAt(i));
            i++;
        }
    }
}