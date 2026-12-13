// Question: https://leetcode.com/problems/product-of-array-except-self/description/

class ProductOfArrayExceptSelf {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int prefixProduct = 1;
        int suffixProduct = 1;
        int[] answer = new int[n];

        Arrays.fill(answer, 1);
        for (int i = 0; i < n; i++) {
            answer[i] *= prefixProduct;
            prefixProduct *= nums[i];
        }
        for (int i = n - 1; i >= 0; i--) {
            answer[i] *= suffixProduct;
            suffixProduct *= nums[i];
        }

        return answer;
    }
}
