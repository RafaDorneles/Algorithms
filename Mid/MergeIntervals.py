class MergeIntervals:
    def merge(self, intervals):
        
        intervals.sort(key=lambda x: x[0])
        
        result = [intervals[0]]
        
        for current_interval in intervals[1:]:
            
            last_merged = result[-1]
            
            if current_interval[0] <= last_merged[1]:
                
                last_merged[1] = max(last_merged[1], current_interval[1])
                
            else:
                
                result.append(current_interval)
                
        return result