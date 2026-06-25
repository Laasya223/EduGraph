package service;

import java.io.FileWriter;
import java.util.Scanner;

import avl.StudentAVL;
import model.Student;

public class StudentService {

    // ADD STUDENT
    public static void addStudent(StudentAVL avl)
            throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== ADD STUDENT =====");

        System.out.print("ID: ");
        int id = sc.nextInt();

        if (avl.exists(id)) {
            System.out.println("\nStudent ID already exists!");
            return;
        }

        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Department: ");
        String dept = sc.nextLine();

        System.out.print("Score: ");
        double score = sc.nextDouble();

        Student student =
                new Student(id, name, dept, score);

        avl.insert(student);

        FileWriter fw =
                new FileWriter("students.csv", true);

        fw.write("\n" +
                id + "," +
                name + "," +
                dept + "," +
                score);

        fw.close();

        System.out.println("\nStudent Added Successfully!");
    }

    // UPDATE STUDENT
    public static void updateStudent(StudentAVL bst) {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== UPDATE STUDENT =====");

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Student s = bst.search(id);

        if (s == null) {

            System.out.println("\nStudent Not Found!");
            return;
        }

        System.out.println("\nCurrent Details:");
        System.out.println(s);

        System.out.print("\nNew Name: ");
        String name = sc.nextLine();

        System.out.print("New Department: ");
        String dept = sc.nextLine();

        System.out.print("New Score: ");
        double score = sc.nextDouble();

        s.setName(name);
        s.setDepartment(dept);
        s.setScore(score);

        System.out.println("\nStudent Updated Successfully!");
        System.out.println(s);
    }

    // DELETE STUDENT
    public static void deleteStudent(StudentAVL bst) {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== DELETE STUDENT =====");

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        Student s = bst.search(id);

        if (s == null) {

            System.out.println("\nStudent Not Found!");
            return;
        }

        System.out.println("\nDeleting:");
        System.out.println(s);

        bst.delete(id);

        System.out.println("\nStudent Deleted Successfully!");
    }

    // SEARCH STUDENT
    public static void searchStudent(StudentAVL bst) {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== SEARCH STUDENT =====");

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        Student s = bst.search(id);

        if (s == null) {
            System.out.println("\nStudent Not Found!");
        } else {
            System.out.println("\nStudent Found:");
            System.out.println(s);
        }
    }
}