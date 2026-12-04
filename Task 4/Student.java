public class Student implements Gradable {

    private int studentId;
    private String name;
    private double marks;
    private String grade;

    public Student(int studentId, String name) {

        this.studentId = studentId;
        this.name = name;
        this.marks = 0;
        this.grade = "Not Graded";
    }

    public void calculateGrade() {

        if (marks >= 90) {
            grade = "A";
        } else if (marks >= 75) {
            grade = "B";
        } else if (marks >= 60) {
            grade = "C";
        } else if(marks >= 40) {
            grade = "D";
        } else {
            grade = "F";
        }
    }

    // Getters
public int getStudentId() {

    return studentId;
}

public String getName() {
    return name;
}

public double getMarks() {
    return marks;
}

public String getGrade() {
    return grade;
}

// Setter
public void setMarks(double marks) {
    this.marks = marks;
}

// Display Student Details
public void displayStudent() {
    System.out.println("Student ID: " + studentId);
    System.out.println("Name: " + name);
    System.out.println("Marks: " + marks);
    System.out.println("Grade: " + grade);
}
    
}