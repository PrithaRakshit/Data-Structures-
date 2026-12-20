class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] neg = new int[n];
        int[] pos = new int[n];
        int posidx = 0;
        int negidx = 0;
        int residx = 0;
        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            if (nums[i] >= 0) {
                pos[posidx] = nums[i];
                posidx++;
            } else {
                neg[negidx] = nums[i];
                negidx++;
            }
        }

        if (negidx == 0) {
            for (int i = 0; i < n; i++) {
                nums[i] = nums[i] * nums[i];
            }
            return nums;
        }

        if (posidx == 0) {
            for (int i = 0; i < n; i++) {
                nums[i] = nums[i] * nums[i];
            }
            int left = 0;
            int right = n - 1;
            while (left < right) {
                int temp = nums[left];
                nums[left] = nums[right];
                nums[right] = temp;
                left = left + 1;
                right = right - 1;
            }
            return nums;
        }

        for (int i = 0; i < posidx; i++) {
            pos[i] = pos[i] * pos[i];
        }
        for (int i = 0; i < negidx; i++) {
            neg[i] = neg[i] * neg[i];
        }

        int left_neg = 0;
        int right_neg = negidx - 1;
        while (left_neg < right_neg) {
            int temp_neg = neg[left_neg];
            neg[left_neg] = neg[right_neg];
            neg[right_neg] = temp_neg;
            left_neg = left_neg + 1;
            right_neg = right_neg - 1;
        }

        int j = 0;
        int k = 0;
        while (j < posidx && k < negidx) {
            if (pos[j] < neg[k]) {
                result[residx] = pos[j];
                j++;
                residx++;
            } else {
                result[residx] = neg[k];
                k++;
                residx++;
            }
        }
        while (j < posidx) {
            result[residx] = pos[j];
            j++;
            residx++;
        }
        while (k < negidx) {
            result[residx] = neg[k];
            k++;
            residx++;
        }

        return result;
    }
}