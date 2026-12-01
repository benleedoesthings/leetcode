class Solution:
    def numWaterBottles(self, numBottles: int, numExchange: int) -> int:
        drank = 0
        filled = numBottles

        while filled >= 1:
            drank += filled
            # all filled are empty except exchanged
            filled = (numBottles // numExchange)
            numBottles = filled + (numBottles % numExchange)

        return drank