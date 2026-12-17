class Solution:
    def subsetsWithDup(self, nums: list[int]) -> list[list[int]]:
        ans = []
        hashcode = 0

        # hash -> list of all frequency maps that have this hash
        hashes = defaultdict(list[defaultdict(int)])
        freq = defaultdict(int)

        def helper(index, curr):
            nonlocal nums, ans, hashcode

            if index >= len(nums):
                curr_copy = curr[:]
                # Check if the hash is alr there, if so you gotta compare w all the indices (sad)
                if hashcode in hashes:
                    for possible in hashes[hashcode]:
                        if possible == freq:
                            return

                ans.append(curr_copy)
                hashes[hashcode].append(freq.copy())
                return

            curr.append(nums[index])
            freq[nums[index]] += 1
            hashcode += nums[index]

            helper(index+1, curr)
            removed = curr.pop()
            hashcode -= removed
            freq[removed] -= 1
            helper(index+1, curr)

        helper(0, [])

        #print(hashes)

        return ans
