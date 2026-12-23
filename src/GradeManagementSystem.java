
import java.util.Scanner;

public class GradeManagementSystem {

    private static Scanner scanner = new Scanner(System.in);
    private static GradeManager manager = new GradeManager();

    private static final String[] SUBJECTS = {
        "Mathematics", "Science", "English",
        "History", "Computer"
    };

    public static void main(String[] args) {

        boolean running = true;

        while (running) {

            System.out.println("\n=== GRADE MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Student Marks");
            System.out.println("2. View All Students");
            System.out.println("3. Calculate Averages");
            System.out.println("4. Find Top Performers");
            System.out.println("5. Generate Report");
            System.out.println("6. Search Student");
            System.out.println("7. Grade Distribution");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {

                    case 1:
                        addStudentMarks();
                        break;

                    case 2:
                        viewAllStudents();
                        break;

                    case 3:
                        calculateAverages();
                        break;

                    case 4:
                        findTopPerformers();
                        break;

                    case 5:
                        generateReport();
                        break;

                    case 6:
                        searchStudent();
                        break;

                    case 7:
                        showGradeDistribution();
                        break;

                    case 8:
                        running = false;
                        System.out.println("Thank you for using Grade Management System!");
                        break;

                    default:
                        System.out.println("Invalid input! Please try again.");
                }

            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    private static void addStudentMarks() {

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Student name cannot be empty.");
            return;
        }

        double[] marks = new double[SUBJECTS.length];

        System.out.println("Enter marks for 5 subjects (out of 100):");

        for (int i = 0; i < marks.length; i++) {

            while (true) {

                try {
                    System.out.print(SUBJECTS[i] + ": ");
                    double mark = scanner.nextDouble();

                    if (mark >= 0 && mark <= 100) {
                        marks[i] = mark;
                        break;
                    } else {
                        System.out.println("Marks must be between 0 and 100.");
                    }

                } catch (Exception e) {
                    System.out.println("Invalid input! Please enter a number.");
                    scanner.nextLine();
                }
            }
        }

        scanner.nextLine();

        StudentGrade student = new StudentGrade(name, marks);
        manager.addStudent(student);
    }




public static void viewAllStudents() {

    System.out.println("\n=== ALL STUDENTS ===");

    if (manager.getStudentCount() == 0) {
        System.out.println("No students found.");
        return;
    }

    System.out.printf("%-20s %-10s %-10s %-10s %-10s %-10s %-10s%n",
            "Student Name", "Math", "Science", "English",
            "History", "Computer", "Average");

    System.out.println("--------------------------------------------------------------------------------");

    for (StudentGrade student : manager.getAllStudents()) {

        double[] marks = student.getMarks();

        System.out.printf("%-20s %-10.2f %-10.2f %-10.2f %-10.2f %-10.2f %-10.2f%n",
                student.getStudentName(),
                marks[0], marks[1], marks[2],
                marks[3], marks[4],
                student.calculateAverage());
    }
}

    private static void calculateAverages() {

        if (manager.getStudentCount() == 0) {
            System.out.println("No student records available.");
            return;
        }

        System.out.println("\n=== STUDENT AVERAGES ===");

        for (StudentGrade student : manager.getAllStudents()) {

            System.out.printf("%s - Average: %.2f - Grade: %s%n",
                student.getStudentName(),
                student.calculateAverage(),
                GradeCalculator.getGrade(student.calculateAverage()));
        }
    }

    private static void findTopPerformers() {

        if (manager.getStudentCount() == 0) {
            System.out.println("No student records available.");
            return;
        }

        StudentGrade topStudent = null;
        double highestAverage = -1;

        for (StudentGrade student : manager.getAllStudents()) {

            if (student.calculateAverage() > highestAverage) {
                highestAverage = student.calculateAverage();
                topStudent = student;
            }
        }

        System.out.println("\n=== TOP PERFORMER ===");
        System.out.println("Student: " + topStudent.getStudentName());

        System.out.printf("Average: %.2f%n", highestAverage);

        System.out.println("Grade: " +
            GradeCalculator.getGrade(highestAverage));
    }

    private static void generateReport() {

        if (manager.getStudentCount() == 0) {
            System.out.println("No student records available.");
            return;
        }

        double totalAverage = 0;
        double highestMark = -1;
        double lowestMark = 101;

        for (StudentGrade student : manager.getAllStudents()) {

            totalAverage += student.calculateAverage();

            for (double mark : student.getMarks()) {

                if (mark > highestMark) {
                    highestMark = mark;
                }

                if (mark < lowestMark) {
                    lowestMark = mark;
                }
            }
        }

        System.out.println("\n=== PERFORMANCE REPORT ===");

        System.out.println("Total Students: " +
            manager.getStudentCount());

        System.out.printf("Class Average: %.2f%n",
            totalAverage / manager.getStudentCount());

        System.out.println("Highest Subject Mark: " + highestMark);
        System.out.println("Lowest Subject Mark: " + lowestMark);
    }

    private static void searchStudent() {

        System.out.print("Enter student name to search: ");
        String name = scanner.nextLine().trim();

        boolean found = false;

        for (StudentGrade student : manager.getAllStudents()) {

            if (student.getStudentName().equalsIgnoreCase(name)) {

                System.out.println("\nStudent Found!");

                System.out.println("Name: " +
                    student.getStudentName());

                System.out.printf("Average: %.2f%n",
                    student.calculateAverage());

                System.out.println("Grade: " +
                    GradeCalculator.getGrade(student.calculateAverage()));

                System.out.println("Highest Mark: " +
                    student.getHighestMark());

                System.out.println("Lowest Mark: " +
                    student.getLowestMark());

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found!");
        }
    }

    private static void showGradeDistribution() {

        if (manager.getStudentCount() == 0) {
            System.out.println("No student records available.");
            return;
        }

        int a = 0;
        int b = 0;
        int c = 0;
        int d = 0;
        int f = 0;

        for (StudentGrade student : manager.getAllStudents()) {

            String grade = GradeCalculator.getGrade(
                student.calculateAverage()
            );

            switch (grade) {

                case "A":
                    a++;
                    break;

                case "B":
                    b++;
                    break;

                case "C":
                    c++;
                    break;

                case "D":
                    d++;
                    break;

                case "F":
                    f++;
                    break;
            }
        }

        System.out.println("\n=== GRADE DISTRIBUTION ===");
        System.out.println("Grade A: " + a);
        System.out.println("Grade B: " + b);
        System.out.println("Grade C: " + c);
        System.out.println("Grade D: " + d);
        System.out.println("Grade F: " + f);
    }
}
