
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.time.format.DateTimeParseException;
import java.util.*;

public class Main {

    static class Student {
        String name;
        String email;
        String password;
        String rollno;
        String dob;

        Student(String name, String email, String password,
                String rollno, String dob) {

            this.name = name;
            this.email = email;
            this.password = password;
            this.rollno = rollno;
            this.dob = dob;
        }
    }

    static Scanner sc = new Scanner(System.in);

    static HashMap<String, Student> students = new HashMap<>();
    static HashSet<String> rollno = new HashSet<>();

    public static void register() {

        System.out.println("Welcome to registration page:");

        System.out.println("Enter your name: (Eg: Abirami Jayamohan)");

        String name ;
        boolean N = true;

        do {
            name = sc.nextLine().trim();

            if (name.isEmpty()) {
                System.out.println("Name field should not be empty");
            }
            else if (!name.matches("[A-Za-z]+(\\s+[A-Za-z]+)*")) {
                System.out.println("Name should contain only alphabetical characters and spaces");
            }
            else {
                N = false;
            }

        } while (N);

        System.out.println("Enter your Kongu-mail Id: (Eg: abi.25cse@kongu.edu)");

        String mail;
        boolean M = true;

        do {
            mail = sc.nextLine().trim();

            if (mail.isEmpty()) {
                System.out.println("E-mail field should not be empty");
            }
            else if (!mail.matches("[A-Za-z0-9._%+-]+@kongu\\.edu")) {
                System.out.println("Enter a valid mail. Mail must end with @kongu.edu");
            }
            else if (students.containsKey(mail)) {
                System.out.println("This mail is already existing! Create a new one");
            }
            else {
                M = false;
            }

        } while (M);

        System.out.println("Create a strong password: (Eg: Abi1@hbus)");

        String password ;
        boolean P = true;

        do {
            password = sc.nextLine().trim();

            if (password.isEmpty()) {
                System.out.println("Password should not be empty");
            }
            else if (password.length() < 8) {
                System.out.println("Password must contain at least 8 characters");
            }
            else if (!password.matches("(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[^a-zA-Z0-9]).+")) {
                System.out.println("Password must contain uppercase, lowercase, digit and special character");
            }
            else {
                P = false;
            }

        } while (P);

        System.out.println("Enter your Roll number: (Eg: 25CSR003)");

        String rno ;
        boolean R = true;

        do {
            rno = sc.nextLine().trim();

            if (rno.isEmpty()) {
                System.out.println("Roll number field should not be empty");
            }
            else if (!rno.matches("25CSR[0-9]{3}")) {
                System.out.println("Roll number should be in format of 25CSR003");
            }
            else if (rollno.contains(rno)) {
                System.out.println("This Roll number is already existing");
            }
            else {
                R = false;
            }

        } while (R);

        System.out.println("Enter your Date of Birth: (Eg: 10/04/2007)");

        String dob ;
        boolean D = true;

        do {
            dob = sc.nextLine().trim();

            if (dob.isEmpty()) {
                System.out.println("D.O.B field should not be empty");
            }
            else {
                try {
                    DateTimeFormatter ff = DateTimeFormatter
                            .ofPattern("dd/MM/uuuu")
                            .withResolverStyle(ResolverStyle.STRICT);

                    LocalDate d = LocalDate.parse(dob, ff);

                    if (d.isAfter(LocalDate.now())) {
                        System.out.println("D.O.B cannot be future date");
                    }
                    else {
                        D = false;
                    }

                }
                catch (DateTimeParseException e) {
                    System.out.println("Date should be in format of DD/MM/YYYY");
                }
            }

        } while (D);

        Student s = new Student(name, mail, password, rno, dob);

        students.put(mail, s);
        rollno.add(rno);

        System.out.println("Registration Successful!!");
    }



    public static void login() {

        System.out.println("Enter your Kongu-mail:");
        String m = sc.nextLine().trim();

        System.out.println("Enter your password:");
        String p = sc.nextLine();

        Student s = students.get(m);

        if (s != null && p.equals(s.password)) {
            System.out.println("Login Successful!");
            home();
        }
        else {
            System.out.println("Invalid e-mail or password");
        }
    }



    public static void home() {

        System.out.println("Welcome to Student Dashboard!!");
        System.out.println("You have successfully logged in.");
    }



    public static void main(String[] args) {

        int n;

        do {
            System.out.println("Welcome to Student Management System");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.println("Select any of the above listed options");

                n = sc.nextInt();

                switch (n) {

                    case 1:
                        register();
                        break;

                    case 2:
                        login();
                        break;

                    case 3:
                        System.out.println("Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid option");
                        break;
                }
        } while (n != 3);

    }
}
