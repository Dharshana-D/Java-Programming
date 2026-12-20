
import java.util.*;

public class Main {

    static void vowelconsonantcount(String str) {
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

        System.out.println(v);
        System.out.println(c);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        vowelconsonantcount(str);
    }
}
