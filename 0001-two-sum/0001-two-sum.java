public class Solution {

	public int[] twoSum(int[] nums, int target) {
		int[] index = { 0, 0 };
		for (int i = 0; i < nums.length; i++) {
			for (int j = i+1; j < nums.length; j++) {
				if (nums[i] + nums[j] == target) {
					index[0] = i;
					index[1] = j;
				}
			}
		}
		return index;
	}

	public static void main(String[] args) {

		Solution s = new Solution();
		int[] arr = { 2, 7, 11, 15 };
		int[] twoSum = s.twoSum(arr, 9);
		System.out.println("["+twoSum[0]+" , "+twoSum[1]+"]");
	}

}