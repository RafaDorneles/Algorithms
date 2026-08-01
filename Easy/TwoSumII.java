package Easy;
public class TwoSumII {

    public int[] twoSum(int[] numbers, int target) {

        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int soma = numbers[left] + numbers[right];

            if (soma == target) {
                return new int[]{left + 1, right + 1};
            }
            if (soma > target) {
                right--;
            }
            if (soma < target) {
                left++;
            }
        }

        return new int[]{};
    }

}