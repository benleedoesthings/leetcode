class Solution:
    def containsNearbyDuplicate(self, nums: list[int], k: int) -> bool:
        last_seen = {}
        smallest_diff = {}
        for i, num in enumerate(nums):
            if num in last_seen:
                smallest_diff[num] = abs(i - last_seen[num])
                if smallest_diff[num] <= k:
                    return True

            last_seen[num] = i

        #print(smallest_diff)

        return False