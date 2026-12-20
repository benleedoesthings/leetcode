class Solution:
    def subArrayRanges(self, nums: list[int]) -> int:
        """
4
small=4
large=4

-2
small=-2
large=-2
4 -2
small=-2
large=4

-3
small=-3
large=-3
-2 -3
small=-3
large=-2
4 -2 -3
small=-3
large=4

4
-3 4
-2 -3 4
4 -2 -3 4
        """
        total = 0

        for i in range(len(nums)):
            small = float('inf')
            large = -1000000001
            for j in range(i, -1, -1):
                small = min(small, nums[j])
                large = max(large, nums[j])

                total += (large - small)

        return total
