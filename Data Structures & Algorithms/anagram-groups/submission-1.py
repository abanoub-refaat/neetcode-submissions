class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        if len(strs) == 1:
            return [strs]
        
        dict1 = {}
        for word in strs:
            key = "".join(sorted(word))
            if key in dict1:
                dict1[key].append(word)
            else:
                dict1.setdefault(key, [word])
        return list(dict1.values())