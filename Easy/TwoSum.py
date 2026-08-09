class TwoSum:
    
    def twoSum(self, nums: list[int], target: int) -> list[int]:
        
        map = {}
        
        for i in range(len(nums)):
            
            complemento = target - nums[i]
            
            if complemento in map:
                return [map[complemento], i]
            else:
                map[nums[i]] = i