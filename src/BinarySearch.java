/*
 * 最简单的算法示例：二分查找
 * 作者：FDE WorkMate
 */
public class BinarySearch {

    /** 在已排序的数组 a 中查找 target，找到返回下标，找不到返回 -1 */
    public static int search(int[] a, int target) {
        int low = 0;
        int high = a.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (a[mid] == target) {
                return mid;
            } else if (a[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] a = {1, 3, 5, 7, 9, 11, 13};
        int target = 7;
        int index = search(a, target);
        System.out.println("数组: " + java.util.Arrays.toString(a));
        System.out.println("查找 " + target + " 的结果下标: " + index);
    }
}
