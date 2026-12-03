import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter English mark: ");
        int a = sc.nextInt();

        System.out.print("Enter Maths mark: ");
        int b = sc.nextInt();

        System.out.print("Enter Science mark: ");
        int c = sc.nextInt();

        System.out.print("Enter Computer mark: ");
        int d = sc.nextInt();

        System.out.print("Enter Tamil mark: ");
        int e = sc.nextInt();

        System.out.println("English: " + a);
        System.out.println("Maths: " + b);
        System.out.println("Science: " + c);
        System.out.println("Computer: " + d);
        System.out.println("Tamil: " + e);
    }
}