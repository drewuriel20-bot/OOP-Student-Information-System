import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {
            StudentManager manager = new StudentManager();

            int choice;

            do {

            System.out.println("\n===== STUDENT INFORMATION SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student Course");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            while(!input.hasNextInt()) {
                System.out.println("Invalid input!");
                input.next();
                System.out.print("Enter choice: ");
            }

            choice = input.nextInt();
            input.nextLine();

            switch(choice) {
                case 1 -> {
                    System.out.print("Enter Name: ");
                    String name = input.nextLine();

                    System.out.print("Enter Age: ");
                    int age = input.nextInt();

                    System.out.print("Enter Student ID: ");
                    int id = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter Course: ");
                    String course = input.nextLine();

                    Student student =
                        new Student(name, age, id, course);

                    manager.addStudent(student);
                }
                case 2 -> manager.viewStudents();
                case 3 -> {
                    System.out.print("Enter Student ID: ");
                    int searchID = input.nextInt();

                    manager.searchStudent(searchID);
                }
                case 4 -> {
                    System.out.print("Enter Student ID: ");
                    int updateID = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter New Course: ");
                    String newCourse = input.nextLine();

                    manager.updateStudent(updateID, newCourse);
                }
                case 5 -> System.out.println("Exiting Program...");
                default -> System.out.println("Invalid Choice!");
            }

        } while(choice != 5);
        }
    }
}