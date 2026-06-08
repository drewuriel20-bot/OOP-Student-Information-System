import java.util.ArrayList;

public class StudentManager {

    @SuppressWarnings("FieldMayBeFinal")
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully!");
    }

    public void viewStudents() {

        if(students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for(Student student : students) {
            student.displayInfo();
        }
    }

    public void searchStudent(int id) {

        for(Student student : students) {

            if(student.getStudentID() == id) {
                student.displayInfo();
                return;
            }
        }

        System.out.println("Student not found.");
    }

    public void updateStudent(int id, String newCourse) {

        for(Student student : students) {

            if(student.getStudentID() == id) {
                student.setCourse(newCourse);
                System.out.println("Student updated successfully!");
                return;
            }
        }

        System.out.println("Student not found.");
    }
}