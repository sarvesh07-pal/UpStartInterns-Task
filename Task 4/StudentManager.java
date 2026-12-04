import  java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.FileNotFoundException;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    public void enrolStudent(Student student) {

        for(Student s : students) {
        
            if(s.getStudentId() == student.getStudentId()) {
                System.out.println("Student already exists !");
                return ;
            }
        }

        students.add(student);
        System.out.println("Student add Successfully ");
    }

    public void gradeStudent(int studentId, double marks) {

        for(Student s : students) {
            
            if(s.getStudentId() == studentId) {
            
                if(marks < 0 || marks > 100) {
                    System.out.println("Invalid Marks !");
                    return ;
                }

                s.setMarks(marks);
                s.calculateGrade();
                
                System.out.println("Student graded Successfully !");
                return;
            }
        }
    }


    public void searchStudent(int studentId) {

        for(Student s : students) {

            if(s.getStudentId() == studentId) {
                s.displayStudent();
                return ;
            }
        }

        System.out.println("Student not Found !");
    }

   public void generateReport() {
    if (students.isEmpty()) {
        System.out.println("No Student Available");
        return;
    }

    System.out.println("\n ===== STUDENT REPORT ======");
    for(Student s : students) {
        s.displayStudent();
        System.out.println("=============================");
    }
   }

   public void saveToFile() {

    try {

        FileWriter writer = new FileWriter("Students.txt");

        for(Student s : students) {

            writer.write(
                s.getStudentId() + "|" +
                s.getName() + "|" +
                s.getMarks() + "\n"
            );
        }

        writer.close();

        System.out.println("Data save Successfully");

    } catch (IOException e) {
        System.out.println("Error saving to data : " + e.getMessage());
    }
   }


public void loadFromFile() {

    try {
        BufferedReader reader =
            new BufferedReader(new FileReader("students.txt"));

        String line;

        while ((line = reader.readLine()) != null) {

            String[] data = line.split("\\|");

            int id = Integer.parseInt(data[0]);
            String name = data[1];
            double marks = Double.parseDouble(data[2]);

            Student student = new Student(id, name);

            student.setMarks(marks);
            student.calculateGrade();

            students.add(student);
        }

        reader.close();

        System.out.println("Student data loaded successfully!");

    } catch (FileNotFoundException e) {

        System.out.println("No previous student data found.");

    } catch (IOException e) {

        System.out.println("Error loading data: " + e.getMessage());
    }
}

}