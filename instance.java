import java.util.*;
class Employee{
  int id = 101;
  String name = "Kannu";
  int salary = 50000;
void display(){
  System.out.println("Employee id : "+id);
  System.out.println("Employee name : "+name);
  System.out.println("Employee salary : "+salary);  
}
}

public class Main {
    public static void main(String[] args) {
      Employee e1 = new Employee();
      e1.display();
    }
}