package Easy;

public class BestTimetoBuyandSellStock {

    public int maxProfit(int[] prices) {
        
        int menorPrecoVisto = prices[0];
        int maiorLucro = 0; 

        for (int i = 1; i < prices.length; i++) {
            
            int lucroHoje = prices[i] - menorPrecoVisto;

            if (lucroHoje > maiorLucro) {
                maiorLucro = lucroHoje;
            }

            if (prices[i] < menorPrecoVisto) {
                menorPrecoVisto = prices[i];
            }
        }

        return maiorLucro;
    }
}