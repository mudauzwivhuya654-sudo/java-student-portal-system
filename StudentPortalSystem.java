import java.util.Scanner;

public class StudentPortalSystem {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        String studentName;
        String username;
        double test1Mark;
        double test2Mark;
        double test3Mark;
        double total;
        double average;


        System.out.print("Enter your Student's Name: ");
        studentName = sc.nextLine();

        System.out.print("Enter your Username: ");
        username = sc.nextLine();

        System.out.print("Enter your Test 1 Mark: ");
        test1Mark = sc.nextInt();

        System.out.print("Enter your Test 2 Mark: ");
        test2Mark = sc.nextInt();

        System.out.print("Enter your Test 3 Mark: ");
        test3Mark = sc.nextInt();

        total = test1Mark + test2Mark + test3Mark;
        average = (total / 300) * 100;
        

        String status1;
        if (average >= 50){
            status1 = "Pass";

        }
        else {
            status1 = "Fail";
        }

        String status;
        if (username.length() >= 8){
            status = "VALID";
        }else {
            status = "INVALID";
        }


        System.out.println();
        System.out.println("------------------------------------------");
        System.out.println("                   REPORT                 ");
        System.out.println("------------------------------------------");
        System.out.println();
        System.out.println("Student Name: " + studentName);
        System.out.println("Username: " + username);
        System.out.println();
        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
        System.out.println();
        System.out.println("Result: " + status1);
        System.out.println();
        System.out.println("Username status: " + status);

    }
}
