package main;

import java.util.List;
import java.util.Scanner;

import avl.StudentAVL;
import bst.CourseBST;
import enrollment.EnrollmentService;
import graph.Graph;
import model.Student;
import service.CourseService;
import service.StudentService;
import util.BalancedBSTBuilder;
import util.CSVLoader;

public class EduGraphMain {

    public static void main(String[] args) throws Exception {

        StudentAVL avl = new StudentAVL();
        CourseBST bst = new CourseBST();
        Graph graph = new Graph();

        // Load Students
        List<Student> students = CSVLoader.loadStudentList("students.csv");

        avl.setRoot(
                BalancedBSTBuilder.buildBalancedBST(
                        students,
                        0,
                        students.size() - 1));

        // Load Courses
        CSVLoader.loadCourses("courses.csv", bst);

        // Load Graph from CSV
        CSVLoader.loadCourseGraph("courses.csv", graph);

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n========== EDUGRAPH ==========");
            System.out.println("1. Student Service");
            System.out.println("2. Course Service");
            System.out.println("3. Enrollment Service");
            System.out.println("4. Exit");
            System.out.print("\nEnter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

            case 1:

                while (true) {

                    System.out.println("\n------ STUDENT SERVICE ------");
                    System.out.println("1. Add Student");
                    System.out.println("2. Update Student");
                    System.out.println("3. Delete Student");
                    System.out.println("4. Search Student");
                    System.out.println("5. Display Students");
                    System.out.println("6. Display Student BST");
                    System.out.println("7. Back");

                    System.out.print("\nEnter Choice : ");

                    int studentChoice = sc.nextInt();

                    switch (studentChoice) {

                    case 1:
                        StudentService.addStudent(avl);
                        break;

                    case 2:
                        StudentService.updateStudent(avl);
                        break;

                    case 3:
                        StudentService.deleteStudent(avl);
                        break;

                    case 4:
                        StudentService.searchStudent(avl);
                        break;

                    case 5:
                        avl.inorder();
                        break;

                    case 6:
                        avl.showTree();
                        break;

                    case 7:
                        break;

                    default:
                        System.out.println("Invalid Choice");
                    }

                    if (studentChoice == 7)
                        break;
                }

                break;

            case 2:

                while (true) {

                    System.out.println("\n------ COURSE SERVICE ------");
                    System.out.println("1. Add Course");
                    System.out.println("2. Update Course");
                    System.out.println("3. Delete Course");
                    System.out.println("4. Search Course");
                    System.out.println("5. Display Courses");
                    System.out.println("6. Display Course BST");
                    System.out.println("7. Back");

                    System.out.print("\nEnter Choice : ");

                    int courseChoice = sc.nextInt();

                    switch (courseChoice) {

                    case 1:
                        CourseService.addCourse(bst);
                        CSVLoader.loadCourseGraph("courses.csv", graph);
                        break;

                    case 2:
                        CourseService.updateCourse(bst);
                        CSVLoader.loadCourseGraph("courses.csv", graph);
                        break;

                    case 3:
                        CourseService.deleteCourse(bst);
                        CSVLoader.loadCourseGraph("courses.csv", graph);
                        break;

                    case 4:
                        CourseService.searchCourse(bst);
                        break;

                    case 5:
                        bst.inorder();
                        break;

                    case 6:
                        bst.showTree();
                        break;

                    case 7:
                        break;

                    default:
                        System.out.println("Invalid Choice");
                    }

                    if (courseChoice == 7)
                        break;
                }

                break;

            case 3:

                while (true) {

                    System.out.println("\n------ ENROLLMENT SERVICE ------");
                    System.out.println("1. Enroll Student");
                    System.out.println("2. Remove Enrollment");
                    System.out.println("3. View Student Courses");
                    System.out.println("4. View Course Students");
                    System.out.println("5. Display Course Graph");
                    System.out.println("6. Topological Sort");
                    System.out.println("7. Check Cycle");
                    System.out.println("8. Back");

                    System.out.print("\nEnter Choice : ");

                    int enrollChoice = sc.nextInt();

                    switch (enrollChoice) {

                    case 1:
                        EnrollmentService.enrollStudent();
                        break;

                    case 2:
                        EnrollmentService.removeEnrollment();
                        break;

                    case 3:
                        EnrollmentService.showStudentCourses();
                        break;

                    case 4:
                        EnrollmentService.showCourseStudents();
                        break;

                    case 5:
                        graph.displayGraph();
                        break;

                    case 6:
                        graph.topologicalSort();
                        break;

                    case 7:

                        if (graph.hasCycle())
                            System.out.println("\nCycle Detected.");
                        else
                            System.out.println("\nNo Cycle Found.");

                        break;

                    case 8:
                        break;

                    default:
                        System.out.println("Invalid Choice");
                    }

                    if (enrollChoice == 8)
                        break;
                }

                break;

            case 4:

                System.out.println("\nThank You!");
                System.exit(0);

            default:
                System.out.println("Invalid Choice");
            }
        }
    }
}