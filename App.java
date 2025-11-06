import java.util.Scanner;
import java.util.Random;
public class App {
    static Scanner scan = new Scanner(System.in);
    static Random rand = new Random();
    public static void main(String[] args) throws Exception {
       int choice;
        System.out.println("Hello, Please enter the password");
        String Password = scan.nextLine();  //Taking password to enter the program
        if (Password.equalsIgnoreCase("Paper")){   //password is "Paper" and ignored case
            System.out.println("Welcome!");
        } else {
            System.out.println("Try Again");  //Loop to let you in or not. No limit of tries YET
            scan.next();
        }
        do {  //Display of options
            System.out.println("Enter a menu option to check ur bank balance or student number generator");
            System.out.println("Option 1: Bank balance");
            System.out.println("Option 2: Student number generator");
            System.out.println("Option 3: To Exit the program");
            choice = scan.nextInt();
            scan.nextLine();

            switch(choice) {    
                case 1 -> BankBalance();
                case 2 -> StudentNumberGen();
                case 3 -> System.out.println("Exitting.....");
                default -> System.out.println("Choose option 1 or 2");
            } 
        } while (choice != 3);
    }
    public static void BankBalance() {  //Shows the bank balance after the correct case sensitive password is entered
        System.out.println("Please enter ur bank password for ur balance");
        String bankPass = scan.nextLine();
        if (bankPass.equals("Chicken Nuggs")) {
            System.out.println("Access granted");
            System.out.println("You have enough for a pint");
        } else {
            System.out.println("THEIF");
        }
    }
    public static void StudentNumberGen() {
        System.out.println("Please enter ur fullname and school for ur number");
        System.out.println("Please enter ur fullname");
        String name = scan.nextLine();
        System.out.println("Please enter ur school");
        String school = scan.nextLine();
        int lastPos = name.lastIndexOf(" ");
        String lastname = name.substring(lastPos +1);
        int number = rand.nextInt(8000);
        String ID = lastname + number +  school.replaceAll("\\s", "");
        System.out.println("Student Number is: " + ID);

    }
}
