import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

class Student{
    int id;
    String name;
    int age;
    String course;
    String mo_no;
    String address;

    Student(int id, String name, int age, String course, String mo_no, String address){
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
        this.mo_no = mo_no;
        this.address = address;
    }
    void Display(){
        System.out.println("ID:" +id);
        System.out.println("Name:" +name);
        System.out.println("Age:" +age);
        System.out.println("Course:" +course);
        System.out.println("Mobile Number:" +mo_no);
        System.out.println("Address:" +address);
        System.out.println("------------------------");

    }
}

public class StudentManagementSystem{
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        loadFromFile();   
        while(true){
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Search Student");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            switch(choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    updateStudent();
                    break;

                case 4:
                    deleteStudent();
                    break;

                case 5:
                    searchStudent();
                    break;

                case 6:
                    saveToFile();   // file me save karega
                    System.out.println("Saving The Data into Text File and Exiting program...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
    static void addStudent(){
        System.out.println("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        for (Student s : students) {
            if (s.id == id) {
            System.out.println("This ID already exists!");
            return;
            }
        }

        System.out.println("Enter name: ");
        String name = sc.nextLine();

        System.out.println("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter course: ");
        String course = sc.nextLine();

        System.out.println("Enter Mobile Number: ");
        String mo_no = sc.nextLine();
        if(mo_no.length() != 10){
            System.out.println("Invalid mobile number");
            return;
        }

        System.out.println("Enter Address: ");
        String address = sc.nextLine();

        Student s = new Student(id, name, age, course, mo_no, address);
        students.add(s);

        System.out.println("Student added successfully!");
    }
    static void searchStudent() {

        System.out.print("Enter Student ID to search: ");
        int id = sc.nextInt();

        for(Student s : students) {

            if(s.id == id) {
                s.Display();
                return;
            }
        }

        System.out.println("Student not found.");
    }
    static void saveToFile() {
        try {
            FileWriter writer = new FileWriter("students.txt");

            for (Student s : students) {
                writer.write(
                    s.id + ", " +
                    s.name + ", " +
                    s.age + ", " +
                    s.course + ", " +
                    s.mo_no + ", " +
                    s.address + "\n"
                );
            }

            writer.close();
            System.out.println("Data saved to file successfully!");

        } catch (IOException e) {
            System.out.println("Error saving data!");
        }
    }

    static void viewStudents() {

        if(students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for(Student s : students) {
            s.Display();
        }
    }
     static void updateStudent() {

        System.out.print("Enter Student ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        for(Student s : students) {

            if(s.id == id) {

                System.out.print("Enter new name: ");
                s.name = sc.nextLine();

                System.out.print("Enter new age: ");
                s.age = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter new course: ");
                s.course = sc.nextLine();

                System.out.println("Enter new mobile number: ");
                s.mo_no = sc.nextLine();

                System.out.print("Enter new Address: ");
                s.address = sc.nextLine();

                System.out.println("Student updated successfully!");
                return;
            }
        }

        System.out.println("Student not found.");
     }
     static void deleteStudent() {

        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();

        for(Student s : students) {

            if(s.id == id) {
                students.remove(s);
                System.out.println("Student deleted successfully!");
                return;
            }
        }

        System.out.println("Student not found.");
    }
    static void loadFromFile() {
        try {
            java.io.BufferedReader reader = new java.io.BufferedReader(
                    new java.io.FileReader("students.txt"));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(", ");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                int age = Integer.parseInt(data[2]);
                String course = data[3];
                String mo_no = data[4];
                String address = data[5];

                Student s = new Student(id, name, age, course, mo_no, address);
                students.add(s);
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("No previous data found.");
        }
    }
}