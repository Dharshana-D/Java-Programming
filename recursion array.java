import java.util.*;

public class Main {

    static boolean isSorted(int arr[],int n) {
      if(n==1){
        return true;
      }
      if(arr[n-1]<arr[n-2]){
        return false;
      }
      return isSorted(arr,n-1);
    }

    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      int arr[] = new int[n];
      for(int i=0;i<n;i++){
        arr[i] = sc.nextInt();
      }
      if(isSorted(arr,n)){
        System.out.print("sorted");
      }
      else{
        System.out.print("not sorted");
      }
    }
}