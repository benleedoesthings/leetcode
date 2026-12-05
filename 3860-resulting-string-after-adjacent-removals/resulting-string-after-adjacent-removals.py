class Solution:
    def resultingString(self, s: str) -> str:
        s_list = []

        for i in range(len(s)):
            if len(s_list) > 0 and (abs(ord(s[i]) - ord(s_list[-1])) == 1 or abs(ord(s[i]) - ord(s_list[-1])) == 25):
                s_list.pop()
            else:
                s_list.append(s[i])

        return "".join(s_list)