class SubstringWithoutRepeatingCharacters:
    
    def lengthOfLongestSubstring(self, s):
        
        set_window = set()
        left = 0
        biggestSize = 0
        
        for right in range(len(s)):
            
            while s[right] in set_window:
                set_window.remove(s[left])
                left += 1
            
            set_window.add(s[right])
            
            tamanho_atual = right - left + 1
            if tamanho_atual > biggestSize:
                biggestSize = tamanho_atual
        
        return biggestSize