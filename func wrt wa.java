import java.util.*;

public class Main {
  static int[] vowelconsonantcount(String str){
    int v=0,c=0;
    for(int i=0;i<str.length();i++){
      char ch = str.toLowerCase().charAt(i);
        if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
        v++;
        else 
        c++;
      }
      return new int[]{v,c};
    }
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      String str = sc.nextLine();
      int arr[] = vowelconsonantcount(str);
      for(int i : arr){
        System.out.println(i+ " ");
      }
    }
}