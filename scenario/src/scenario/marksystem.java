package scenario;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;


class Student {
    int id;
    String name;
    int mark1;
    int mark2;
    int mark3;
    int total;
    double average;
    String result;

 
    void calculateresult() {
        total = mark1 + mark2 + mark3;
        average = total / 3.0;

        if (mark1 >= 35 && mark2 >= 35 && mark3 >= 35){
            result = "PASS";
        }
        else {
            result = "FAIL";}
        
    }
}

public class marksystem{
public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    List<Student> studentList = new ArrayList<>();

    System.out.print("Enter number of students: ");
     int n = sc.nextInt();

    
        for (int i = 0; i < n; i++) {

            Student s = new Student();

            System.out.println("Enter student detail " + (i + 1));

       System.out.print("ID:");
            s.id = sc.nextInt();

            sc.nextLine(); 

       System.out.print("Name:");
            s.name = sc.nextLine();

            System.out.print("Mark 1: ");
            s.mark1 = sc.nextInt();

      System.out.print("Mark 2: ");
            s.mark2 = sc.nextInt();

    System.out.print("Mark 3: ");
            s.mark3 = sc.nextInt();

            s.calculateresult();
            studentList.add(s);  
        }
        System.out.println("RESULT");

        for (int i = 0; i < studentList.size(); i++) {

            Student s = studentList.get(i);

        System.out.println( s.id);
         System.out.println ( s.name);
        System.out.println( s.total);
        System.out.println(  s.average);
            System.out.println( s.result);
           
        }

        sc.close();
    }
}
