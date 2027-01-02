class Solution:
    def secondHighest(self, s: str) -> int:
        digits = set()
        for ch in s:
            if ch in "0123456789":
                digits.add(int(ch))

        if len(digits) < 2:
            return -1

        return sorted(digits, reverse=True)[1]
        