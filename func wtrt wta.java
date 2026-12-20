import java.util.*;

public class Main {
  static void count(){
    Scanner sc = new Scanner(System.in);
    String s = sc.nextLine();
    int v=0,c=0;
    for(int i=0;i<s.length();i++){
      char ch = Character.toLowerCase(s.charAt(i));
      if(ch>='a' && ch<='z'){
        if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
        v++;
        else 
        c++;
      }
    }
    System.out.println("vowels:" +v);
    System.out.println("consonants:" +c);
  }
    public static void main(String[] args) {
      count();
    }
}