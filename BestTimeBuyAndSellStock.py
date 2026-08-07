class BestTimeBuyAndSellStock:

    def maxProfit(self, prices: list[int]) -> int:
        
        minorPrice = prices[0]
        maxPro = 0
        
        for i in range(1, len(prices)):
            
            proftToday = prices[i] - minorPrice
            
            if proftToday > maxPro:
                maxPro = proftToday
            
            if prices[i] < minorPrice:
                minorPrice = prices[i]
        
        return maxPro