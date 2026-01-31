import java.io.*;
import java.util.*;



class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    private int id;
    private String name;
    private double grade;

    public Student(int id, String name, double grade) {
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getGrade() { return grade; }
    public void setGrade(double grade) { this.grade = grade; }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %-15s | Grade: %.2f", id, name, grade);
    }
}

public class Evangelista_Erikaproject {
    private static final String FILE_NAME = "database.ser";
    private static List<Student> studentList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        loadData();

        boolean running = true;
        while (running) {
            System.out.println("\n===== STUDENT RECORD=====");
            System.out.println("1. Add New Record"); 
            System.out.println("2. Retrieve All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit & Save");
            System.out.print("Select an option: ");

            int choice = getValidInt();

            switch (choice) {
                case 1 -> addRecord();
                case 2 -> retrieveStudents();
                case 3 -> updateStudent();
                case 4 -> deleteStudent();
                case 5 -> {
                    saveData();
                    System.out.println("Data saved successfully. Exiting...");
                    running = false;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void addRecord() {
        System.out.print("Enter Student ID: ");
        int id = getValidInt();
        
        for (Student s : studentList) {
            if (s.getId() == id) {
                System.out.println("Error: ID " + id + " already exists.");
                return;
            }
        }

        System.out.print("Enter Student Name: ");
        scanner.nextLine(); 
        String name = scanner.nextLine();

        System.out.print("Enter Student Grade: ");
        double grade = getValidDouble();

        studentList.add(new Student(id, name, grade));
        
        System.out.println("Student record added successfully."); 
    }

    private static void retrieveStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No records found.");
        } else {
            System.out.println("\n--- Student Records ---");
            for (Student s : studentList) {
                System.out.println(s);
            }
        }
    }

    private static void updateStudent() {
        System.out.print("Enter Student ID to update: ");
        int id = getValidInt();
        
        for (Student s : studentList) {
            if (s.getId() == id) {
                System.out.print("Enter New Name: ");
                scanner.nextLine();
                s.setName(scanner.nextLine());
                System.out.print("Enter New Grade: ");
                s.setGrade(getValidDouble());
                System.out.println("Record updated successfully.");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    private static void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        int id = getValidInt();
        if (studentList.removeIf(s -> s.getId() == id)) {
            System.out.println("Record deleted successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    private static int getValidInt() {
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter a number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    private static double getValidDouble() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input. Enter a decimal grade: ");
            scanner.next();
        }
        return scanner.nextDouble();
    }

    private static void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(studentList);
        } catch (IOException e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadData() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            studentList = (List<Student>) ois.readObject();
        } catch (Exception e) {
            studentList = new ArrayList<>();
        }
    }
}