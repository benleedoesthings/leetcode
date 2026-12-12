class Solution:
    def maxProduct(self, nums: List[int]) -> int:
        # Find top 2 largest magnitude #s
        ans = 1
        first = 0
        second = 0
        for num in nums:
            curr = abs(num)
            if curr > first:
                second = first
                first = curr
            elif curr > second:
                second = curr

        return first * second * 100000

            