import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your blood group: ");
        String blood = sc.nextLine();

        System.out.println("Blood Group: " + blood);
    }
}