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
            sb.append(strs[0].charAt(i));
            i++;
        }
    }
}