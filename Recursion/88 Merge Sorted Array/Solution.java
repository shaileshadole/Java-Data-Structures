class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

        int[] array = new int[m + n];
        int i = 0, j = 0, k = 0;

        while (i < m && j < n) {
            if (nums1[i] <= nums2[j]) {
                array[k] = nums1[i];
                i++;
                k++;
            } else {
                array[k] = nums2[j];
                j++;
                k++;
            }
        }

        // Phaila array khali kar
        while (i < m) {
            if (nums1[i] == 0) {
                continue;
            }
            array[k] = nums1[i];
            System.out.println(array[k] + " gela");
            i++;
            k++;
        }

        // also 2nd array khali kar
        while (j < n) {
            array[k] = nums2[j];
            System.out.println(array[k] + " gela");
            j++;
            k++;
        }

        // Coping ans Array to nums1 array
        for (int l = 0; l < (m + n); l++) {
            nums1[l] = array[l];
        }

        System.out.println("\nNums 1 Array");
        for (int z = 0; z < m + n; z++) {
            System.out.print(nums1[z] + " ");
        }
    }

    public static void main(String[] args) {

        int[] nums1 = { -50, -48, -47, -47, -46, -44, -43, -43, -41, -39, -38, -37, -37, -37, -33, -33, -32, -31, -29,
                -29, -27, -26, -26, -26, -25, -25, -24, -24, -23, -22, -22, -22, -18, -17, -17, -14, -14, -11, -11, -11,
                -6, -5, -5, -5, -5, -4, -1, 0, 2, 2, 2, 2, 5, 6, 7, 7, 9, 10, 13, 13, 14, 14, 18, 21, 21, 21, 22, 24,
                24, 24, 25, 26, 26, 29, 29, 29, 30, 30, 31, 31, 32, 33, 34, 34, 34, 35, 38, 40, 41, 42, 43, 44, 44, 46,
                46, 47, 47, 48, 49, 49 };
        int[] nums2 = {};
        int m = 100, n = 0;

        Solution shailesh = new Solution();
        shailesh.merge(nums1, m, nums2, n);

    }
}