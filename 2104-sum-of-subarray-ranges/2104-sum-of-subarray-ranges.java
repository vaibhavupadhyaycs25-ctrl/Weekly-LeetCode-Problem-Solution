class Solution {
    public long subArrayRanges(int[] nums) {
        return maxima(nums) + maxima(Arrays.stream(nums).map(x -> -x).toArray());
    }

    private long maxima(int[] nums) {  
        int n = nums.length, top = 0;
        int[] stack = new int[n + 2];  
        stack[0] = -1;
        long total = 0;
        for (int r = 0; r <= n; r++) {
            while (top > 0 && (r == n || nums[stack[top]] <= nums[r])) {
                int i = stack[top--], l = stack[top];
                total += (long) nums[i] * (i - l) * (r - i); 
            }
            stack[++top] = r;
        }
        return total;
    }
}