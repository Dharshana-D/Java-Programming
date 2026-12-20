import java.util.*;

public class Main {

    static int secmax(int arr[], int n) {

        int max = Integer.MIN_VALUE;
        int sec = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (arr[i] > max) {
                sec = max;
                max = arr[i];
            }
            else if (arr[i] > sec && arr[i] != max) {
                sec = arr[i];
            }
        }

        return sec;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int arr[] = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int result = secmax(arr, n);

        if (result == Integer.MIN_VALUE)
            System.out.println("No second maximum");
        else
            System.out.println(result);
    }
}