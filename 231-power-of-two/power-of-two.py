class Solution:
    def isPowerOfTwo(self, n: int) -> bool:
        # n = 2^x where x is an integer
        # log2(n) = x
        if n <= 0:
            return False

        val = math.log2(n)
        return val == int(val)