# practice.py — Python 速成练习
def reverse_string(s):
    return s[::-1]

def word_count(sentence):
    words = sentence.split()
    freq={}
    for word in words:
        freq[word] = freq.get(word, 0) + 1
    return freq

def dedup_keep_order(items):
    seen = set()
    result = []
    for item in items:
        if item not in seen:
            seen.add(item)
            result.append(item)
    return result

def is_prime(s):
    if s <= 1:
        return False
    for i in range(2, int(s**0.5) + 1):
        if s % i == 0:
            return False
    return True

def sort_by_second_col(data):
    return sorted(data, key=lambda x: x[1])

if __name__ == '__main__':
    print(reverse_string("hello"))
    print(word_count("apple banana apple"))
    print(dedup_keep_order([1, 2, 2, 3, 1, 4]))
    print(is_prime(17))
    print(is_prime(10))
    print(sort_by_second_col([[1,3],[2,1],[3,2]]))

