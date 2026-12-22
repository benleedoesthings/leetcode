class Solution:
    def check(self, n):
        i = 0
        sums = [n]

        value = n
        while value != 1 and i < 100:
            temp = value
            value = 0
            while temp > 0:
                digit = temp % 10
                value += digit * digit
                temp = temp // 10

            sums.append(value)

            i += 1

        print(sums)

        return value == 1

    def isHappy(self, n: int) -> bool:
        """
1 true
2 = 2^2 = 4, 4^2 = 16, 1^2 + 6^2 = 2 + 36 = 38

3 = 3^2 = 9, 9^2 = 81, 8^2 + 1^2 = 64 + 1 = 65, 6^2 + 5^2 = 36 + 25 = 61, 6^2 + 1^2 = 36 + 1 = 37
3^2 + 7^2 = 58, 5^2 + 8^2 = 89, 8^2 + 
"""
        value = n
        while value != 1:
            if value == 4:
                return False

            temp = value
            value = 0
            while temp > 0:
                digit = temp % 10
                value += digit * digit
                temp = temp // 10

        return True