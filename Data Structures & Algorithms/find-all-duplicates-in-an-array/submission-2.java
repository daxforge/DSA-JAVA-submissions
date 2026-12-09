
class Solution {
    public int[] findDuplicates(int[] nums) {
        int n = nums.length;
        int[] temp = new int[n];
        int count = 0;

        for (int i = 0; i < n; i++) {
            int index = Math.abs(nums[i]) - 1;

            if (nums[index] < 0) {
                temp[count++] = index + 1;
            } else {
                nums[index] = -nums[index];
            }
        }

        int[] result = new int[count];

        for (int i = 0; i < count; i++) {
            result[i] = temp[i];
        }

        return result;
    }
}
