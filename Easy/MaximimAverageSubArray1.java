package Easy;

public class MaximimAverageSubArray1 {

    public double findMaxAverage(int[] nums, int k) {

        int soma = 0;

        for (int i = 0; i < k; i++) {
            soma += nums[i];
        }

        int maiorSoma = soma;

        for (int i = k; i < nums.length; i++) {

            soma = soma - nums[i - k] + nums[i];

            if (soma > maiorSoma) {
                maiorSoma = soma;
            }
        }

        return (double) maiorSoma / k;
    }
}