class Solution:
    def toggleLightBulbs(self, bulbs: list[int]) -> list[int]:
        ans = set()
        for bulb in bulbs:
            if bulb not in ans:
                ans.add(bulb)
            else:
                ans.remove(bulb)

        return sorted(list(ans))