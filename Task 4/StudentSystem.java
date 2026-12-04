
import java.util.Scanner;

public class StudentSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentManager manager = new StudentManager();

        // Load previous student data
        manager.loadFromFile();

        int choice;

        do {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Enrol Student");
            System.out.println("2. Grade Student");
            System.out.println("3. Search Student");
            System.out.println("4. Generate Student Report");
            System.out.println("5. Save Data");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    Student student = new Student(id, name);

                    manager.enrolStudent(student);

                    break;

                case 2:

                    System.out.print("Enter Student ID: ");
                    int gradeId = sc.nextInt();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    manager.gradeStudent(gradeId, marks);

                    break;

                case 3:

                    System.out.print("Enter Student ID: ");
                    int searchId = sc.nextInt();

                    manager.searchStudent(searchId);

                    break;

                case 4:

                    manager.generateReport();

                    break;

                case 5:

                    manager.saveToFile();

                    break;

                case 6:

                    manager.saveToFile();

                    System.out.println("Exiting Student Management System...");

                    break;

                default:

                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
