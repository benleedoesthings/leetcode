class Solution:
    def resultingString(self, s: str) -> str:
        def should_remove(ch1, ch2):
            if (ch1 == "a" and ch2 == "z") or (ch1 == "z" and ch2 == "a"):
                return True

            return abs(ord(ch1) - ord(ch2)) == 1

        s_list = []

        for i in range(len(s)):
            if len(s_list) > 0 and should_remove(s_list[-1], s[i]):
                s_list.pop()
            else:
                s_list.append(s[i])

            #print(s_list)

        return "".join(s_list)

"""
abc

c



"""