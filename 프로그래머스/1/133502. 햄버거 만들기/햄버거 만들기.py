def solution(ingredient):
    result = 0
    burger = [1, 2, 3, 1]
    stack = []
    for i in ingredient:
        stack.append(i)
        if stack[-4:] == burger:
            result += 1
            for k in range(4):
                stack.pop()
            
    return result