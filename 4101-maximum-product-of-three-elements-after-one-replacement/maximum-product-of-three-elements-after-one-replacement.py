class Solution:
    def maxProduct(self, nums: List[int]) -> int:
        # target a 0 first
        # if no 0:
        # lets pretend negative signs arent real
        # 10^5 is the only thing you should replace
        # 4, 3, 2, 1
        # pick the 3 greatest elements to include
        # replace the smallest of 3 with 10^5, done
        # 4, 3, 2 -> 4, 3, 10^5

        # 3, 1, -2, -4
        
        # 3*1*-4*-10^5, thats more than 3*1*-2*-10^5
        # 3 greatest magnitude #s, replace with 10^5 w correct sign

        # -5, 7, 1
        # 7, -5, 1

        ans_sign = 1
        total_prod = 1

        nums.sort(key=lambda x: abs(x), reverse=True)
        nums = nums[:3] # top 3 only

        # Check for multiple 0's, if so, thats invalid
        # there would be more than one 0 if 0 is NOT the last item as it's sorted
        for i, num in enumerate(nums):
            if num == 0:
                if i != len(nums) - 1:
                    return 0
                else:
                    # O(2) is O(1), who cares -me, 2026
                    return max(100000 * total_prod, -100000 * total_prod)
            elif num < 0:
                ans_sign *= -1

            total_prod *= num

        # Remove the last number, replace that with 10^5
        total_prod = total_prod // nums[-1]

        return max(100000 * total_prod, -100000 * total_prod)        
        