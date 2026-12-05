class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int n = mountainArr.length();
        int pivot = getPivot(mountainArr);

        int index = binarySearch(0, pivot, target, mountainArr, true);

        if (index != -1) {
            return index;
        }

        return binarySearch(pivot + 1, n - 1, target, mountainArr, false);
    }

    private int getPivot(MountainArray mountainArr) {
        int low = 0, high = mountainArr.length() - 1;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (mountainArr.get(mid) < mountainArr.get(mid + 1)) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }

    private int binarySearch(int low, int high, int target, MountainArray mountainArr, boolean ascending) {
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int num = mountainArr.get(mid);

            if (num == target) {
                return mid;
            }

            if (ascending) {
                if (num < target) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            } else {
                if (num < target) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }
        }

        return -1;
    }
}