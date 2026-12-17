class Solution {
    public int search(int[] nums, int target) {
        int pivot = findPivot(nums);
        int leftAnswer = binarySearch(nums, target, 0, pivot-1);

        return (leftAnswer != -1) ? leftAnswer : binarySearch(nums, target, pivot, nums.length-1);
    }

    public int findPivot(int[] nums) {
        int l = 0;
        int r = nums.length - 1;

        while(l<r) {
            int mid = (l+r)/2;

            if(nums[mid] > nums[r]) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }

        return l;
    }

    public int binarySearch(int[] nums, int target, int l, int r) {
        while(l <= r) {
            int mid = (l+r)/2;

            if(nums[mid] == target) {
                return mid;
            } else if(target > nums[mid]) {
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }

        return -1;
    }
}








