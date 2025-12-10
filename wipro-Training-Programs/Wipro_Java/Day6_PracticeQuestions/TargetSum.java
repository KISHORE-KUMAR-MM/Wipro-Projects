import java.util.*;

public class TargetSum {
    static int[] twoSum(int n, int[] nums, int target) {
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (nums[i] + nums[j] == target) return new int[]{i, j};
            }
        }
        return new int[]{-1, -1};
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) arr[i] = in.nextInt();
        int target = in.nextInt();
        int[] ans = twoSum(n, arr, target);
        System.out.println("(" + ans[0] + " , " + ans[1] + ")");
    }
}
