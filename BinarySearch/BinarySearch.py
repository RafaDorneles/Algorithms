class BinarySearch:
    def search(self, nums: list[int], target: int) -> int:
        
        left = 0
        right = len(nums) - 1

        while left <= right:
            
            meio = (left + right) // 2
            
            if nums[meio] == target:
                return meio
            
            elif nums[meio] > target:
                right = meio - 1
            
            else:
                left = meio + 1
        
        return -1