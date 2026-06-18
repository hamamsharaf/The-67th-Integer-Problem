import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();

            int[] arr = new int[n + 2];
            for (int i = 1; i <= n; i++) {
                arr[i] = sc.nextInt();
            }

            int pivot = sc.nextInt();

            arr[0] = arr[pivot];
            arr[n + 1] = arr[pivot];

            int leftChanges = 0;
            int rightChanges = 0;

            for (int i = 0; i < pivot; i++) {
                if (arr[i] != arr[i + 1]) {
                    leftChanges++;
                }
            }

            for (int i = pivot; i < n + 1; i++) {
                if (arr[i] != arr[i + 1]) {
                    rightChanges++;
                }
            }

            System.out.println(Math.max(leftChanges, rightChanges));
        }

        sc.close();
    }
}