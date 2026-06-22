import java.util.Scanner;

public class assignment {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //Variables
        String fullName, indexNumber, gender, department;
        int age, level;
        double gpa;
        String adultStatus, academicClass;

        //Input
        System.out.println("Enter Full Name");
        fullName = input.nextLine();
        System.out.println("Enter index Number");
        indexNumber = input.nextLine();
        System.out.println("Enter age");
        age = input.nextInt();

        input.nextLine(); // clear buffer

        System.out.println("Enter gender");
        gender = input.nextLine();
        System.out.println("Enter department");
        department = input.nextLine();
        System.out.println("Enter GPA");
        gpa = input.nextDouble();
        System.out.println("Enter level");
        level = input.nextInt();

        //Determine Adult Status
        if (age >= 18) {
            adultStatus = "YES";
        } else {
            adultStatus = "NO";
        }
        //Determine Academic Classification
        if (gpa >= 3.5 && gpa <= 4.0) {
            academicClass = "first class";
        }
     else if (gpa >= 3.0 && gpa <= 3.49) {
         academicClass = "Second class upper";
        }
     else if (gpa >= 2.5 && gpa <= 2.99){
         academicClass = "Second class lower";
        }
     else{
         academicClass = "pass";
        }
     //Output
        System.out.println("\n==== STUDENT PROFILE====");
        System.out.println("Name: "+ fullName);
        System.out.println("Index: "+ indexNumber);
        System.out.println("age:"+ age);
        System.out.println("gender: "+ gender);
        System.out.println("Department: "+department);
        System.out.println("level: "+ level);
        System.out.println("gpa: "+ gpa);

        System.out.println();
        System.out.println("Adult Status: "+ adultStatus);
        System.out.println("Academic Class: "+academicClass);

        System.out.println("=============================");
        input.close();
    }
}