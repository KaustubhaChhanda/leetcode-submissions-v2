class Solution {
    int count = 0;

    public int reversePairs(int[] nums) {
        sort(nums, 0, nums.length - 1);

        System.out.println(Arrays.toString(nums));

        return count;
    }

    private void sort(int[] nums, int left, int right) {
        if (left >= right) {
            return;
        }

        int mid = left + (right - left) / 2;

        sort(nums, left, mid);
        sort(nums, mid + 1, right);
        merge(nums, left, mid, right);
    }

    private void merge(int[] nums, int left, int mid, int right) {
        int[] first = new int[mid - left + 1];
        int[] second = new int[right - mid];

        for (int i = 0; i < first.length; i++) {
            first[i] = nums[i + left];
        }

        for (int j = 0; j < second.length; j++) {
            second[j] = nums[j + mid + 1];
        }

        int index = 0;

        for (int i = 0; i < first.length; i++) {
            while (index < second.length && (long) first[i] > (long) 2 * second[index]) {
                index++;
            }

            count+= index;
        }

        int i = 0, j = 0, k = left;

        while (i < first.length && j < second.length) {
            if (first[i] < second[j]) {
                nums[k] = first[i++];
            } else {
                nums[k] = second[j++];
            }

            k++;
        }

        while (i < first.length) {
            nums[k++] = first[i++];
        }

        while (j < second.length) {
            nums[k++] = second[j++];
        }
    }
}