import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> pos = new HashMap<>(nums.length);
        
        // Store initial index of each distinct number
        for (int i = 0; i < nums.length; i++) {
            pos.put(nums[i], i);
        }
        
        // Apply each replacement in O(1) average time
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];
            
            int idx = pos.get(oldVal);
            nums[idx] = newVal;
            
            pos.remove(oldVal);
            pos.put(newVal, idx);
        }
        
        return nums;
    }
}
