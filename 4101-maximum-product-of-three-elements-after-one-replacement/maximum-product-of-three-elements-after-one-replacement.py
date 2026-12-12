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

        return max(first*second*100000, first*second*-100000)

            