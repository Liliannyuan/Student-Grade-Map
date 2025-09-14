import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class StudentGradeMap2 {

    public static String printMenuAndGetChoice() {
        Scanner input = new Scanner(System.in);
        System.out.println("\nMENU:");
        System.out.println("1 - Add a student");
        System.out.println("2 - Remove a student");
        System.out.println("3 - Modify a student's grade");
        System.out.println("4 - Print all grades");
        System.out.println("0 - Quit");
        System.out.print("Enter: ");
        return input.nextLine();
    }

    public static void printGrades(Map<Student, String> studentToGradeMap) {
        System.out.println("\nStudent Grade List:");
        for (Map.Entry<Student, String> entry : studentToGradeMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    public static void modifyStudent(Map<Student, String> studentToGradeMap,Map<Integer, Student> idToStudentMap) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter student ID to modify: ");
        int id = input.nextInt();
        input.nextLine(); // consume newline

        Student student = idToStudentMap.get(id);
        if (student != null) {
            System.out.print("Enter new grade: ");
            String grade = input.nextLine();
            studentToGradeMap.put(student, grade);
            System.out.println("Updated grade for: " + student);
        } else {
            System.out.println("Student not found.");
        }
    }

    public static void removeStudent(Map<Student, String> studentToGradeMap,Map<Integer, Student> idToStudentMap) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter student ID to remove: ");
        int id = input.nextInt();

        Student student = idToStudentMap.remove(id);
        if (student != null) {
            studentToGradeMap.remove(student);
            System.out.println("Removed: " + student);
        } else {
            System.out.println("Student not found.");
        }
    }

    public static void addStudent(Map<Student, String> studentToGradeMap, Map<Integer, Student> idToStudentMap) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter ID: ");
        int id = input.nextInt();
        input.nextLine(); // consume newline

        if (idToStudentMap.containsKey(id)) {
            System.out.println("Student ID already exists.");
            return;
        }

        System.out.print("Enter first name: ");
        String firstName = input.nextLine();
        System.out.print("Enter last name: ");
        String lastName = input.nextLine();
        System.out.print("Enter grade: ");
        String grade = input.nextLine();

        Student newStudent = new Student(firstName, lastName, id);
        studentToGradeMap.put(newStudent, grade);
        idToStudentMap.put(id, newStudent);
        System.out.println("Student added: " + newStudent);
    }

    public static void main(String[] args) {
        Map<Student, String> studentToGradeMap = new TreeMap<>();
        Map<Integer, Student> idToStudentMap = new HashMap<>();
        String x;

        do {
            x = printMenuAndGetChoice().toUpperCase();
            switch (x) {
                case "1":
                    addStudent(studentToGradeMap, idToStudentMap);
                    break;
                case "2":
                    removeStudent(studentToGradeMap, idToStudentMap);
                    break;
                case "3":
                    modifyStudent(studentToGradeMap, idToStudentMap);
                    break;
                case "4":
                    printGrades(studentToGradeMap);
                    break;
                case "0":
                    System.out.println("Bye!");
                    break;
                default:
                    System.out.println("That does not exist, try again.");
            }
        } while (!x.equals("0"));
    }
}

