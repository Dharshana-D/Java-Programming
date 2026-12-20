
import java.util.*;

public class Main {

    static int[] vowelconsonantcount() {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        int v = 0, c = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.toLowerCase().charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u') {
                v++;
            }
            else if (ch >= 'a' && ch <= 'z') {
                c++;
            }
        }

        return new int[]{v, c};
    }

    public static void main(String[] args) {

        int arr[] = vowelconsonantcount();

        for (int i : arr) {
            System.out.println(i);
        }
    }
}
