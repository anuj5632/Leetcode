class Solution {
    int size = 100001;
    int[] tree = new int[2 * size];

    public int query(int left, int right) {
        left += size;
        right += size;

        int max = 0;

        while(left <= right) {
            if(left % 2 == 1) {
                max = Math.max(max, tree[left]);
                left++;
            }

            if(right % 2 == 0) {
                max = Math.max(max, tree[right]);
                right--;
            }

            left /= 2;
            right /= 2;
        }

        return max;
    }

    public void update(int index, int value) {
        index += size;

        tree[index] = Math.max(tree[index], value);

        while(index > 1) {
            index /= 2;

            tree[index] = Math.max(tree[2 * index],
                                   tree[2 * index + 1]);
        }
    }

    public int lengthOfLIS(int[] nums, int k) {
        int ans = 0;

        for(int i = 0; i < nums.length; i++) {
            int left = Math.max(0, nums[i] - k);
            int right = nums[i] - 1;

            int max = query(left, right);

            update(nums[i], max + 1);

            ans = Math.max(ans, max + 1);
        }

        return ans;
    }
}