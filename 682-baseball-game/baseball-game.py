class Solution:
    def calPoints(self, operations: list[str]) -> int:
        stack = []
        ret = 0

        for op in operations:
            if op == "C":
                ret -= stack.pop()
            elif op == "D":
                stack.append(int(stack[-1]) * 2)
                ret += stack[-1]
            elif op == "+":
                stack.append(int(stack[-1]) + int(stack[-2]))
                ret += stack[-1]
            else:
                stack.append(int(op))
                ret += stack[-1]

        return ret