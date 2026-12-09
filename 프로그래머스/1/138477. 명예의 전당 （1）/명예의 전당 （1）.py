def solution(k, score):
    result = []
    info = []
    for i in score:
        if len(result) < k:
            info.append(i)
        else:
            if min(info) < i:
                info.remove(min(info))
                info.append(i)
        result.append(min(info))
    return result