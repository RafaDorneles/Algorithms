package Easy;
import java.util.HashMap;

class TwoSUm {
    public int[] twoSum(int[] nums, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complemento = target - nums[i];

            if (map.containsKey(complemento)) {
                return new int[] { map.get(complemento), i }; 
            } else {
               map.put(nums[i], i);
            }
        }

        return new int[]{};

    }
}