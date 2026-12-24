class Solution:
    def majorityElement(self, nums: List[int]) -> int:
        count = {}
        res , countMax = 0,0

        for n in nums:
            count[n] = 1 + count.get(n,0)
            res = n if count[n] > countMax else res
            countMax = max(countMax , count[n])
        return res