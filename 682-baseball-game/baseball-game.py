class Solution:
    def calPoints(self, operations: list[str]) -> int:
        ans = []

        for op in operations:
            if op == "C":
                ans.pop()
            elif op == "D":
                ans.append(int(ans[-1]) * 2)
            elif op == "+":
                ans.append(int(ans[-1]) + int(ans[-2]))
            else:
                ans.append(int(op)) 

        return sum(ans)