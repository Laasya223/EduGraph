package service;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

import bst.CourseBST;
import model.Course;

public class CourseService {

    // ADD COURSE
    public static void addCourse(CourseBST bst)
            throws IOException {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== ADD COURSE =====");

        System.out.print("Enter Course ID: ");
        int id = sc.nextInt();

        if (bst.exists(id)) {
            System.out.println("\nCourse ID already exists!");
            return;
        }

        sc.nextLine();

        System.out.print("Enter Course Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Credits: ");
        int credits = sc.nextInt();

        System.out.print("Enter Prerequisite Course ID (0 if none): ");
        int prerequisite = sc.nextInt();

        if (prerequisite != 0 && !bst.exists(prerequisite)) {
            System.out.println("\nPrerequisite Course does not exist!");
            return;
        }

        System.out.print("Enter Weight: ");
        int weight = sc.nextInt();

        Course course = new Course(
                id,
                name,
                credits,
                prerequisite,
                weight);

        bst.insert(course);

        FileWriter fw = new FileWriter("courses.csv", true);

        fw.write("\n"
                + id + ","
                + name + ","
                + credits + ","
                + prerequisite + ","
                + weight);

        fw.close();

        System.out.println("\nCourse Added Successfully!");
        System.out.println(course);
    }

    // UPDATE COURSE
    public static void updateCourse(CourseBST bst) {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== UPDATE COURSE =====");

        System.out.print("Enter Course ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Course course = bst.search(id);

        if (course == null) {
            System.out.println("\nCourse Not Found!");
            return;
        }

        System.out.println("\nCurrent Details:");
        System.out.println(course);

        System.out.print("\nNew Course Name: ");
        String name = sc.nextLine();

        System.out.print("New Credits: ");
        int credits = sc.nextInt();

        System.out.print("New Prerequisite: ");
        int prerequisite = sc.nextInt();

        System.out.print("New Weight: ");
        int weight = sc.nextInt();

        course.setCourseName(name);
        course.setCredits(credits);
        course.setPrerequisite(prerequisite);
        course.setWeight(weight);

        System.out.println("\nCourse Updated Successfully!");
        System.out.println(course);
    }

    // DELETE COURSE
    public static void deleteCourse(CourseBST bst) {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== DELETE COURSE =====");

        System.out.print("Enter Course ID: ");
        int id = sc.nextInt();

        Course course = bst.search(id);

        if (course == null) {
            System.out.println("\nCourse Not Found!");
            return;
        }

        System.out.println("\nDeleting:");
        System.out.println(course);

        bst.delete(id);

        System.out.println("\nCourse Deleted Successfully!");
    }

    // SEARCH COURSE
    public static void searchCourse(CourseBST bst) {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== SEARCH COURSE =====");

        System.out.print("Enter Course ID: ");
        int id = sc.nextInt();

        Course course = bst.search(id);

        if (course == null) {
            System.out.println("\nCourse Not Found!");
        } else {
            System.out.println("\nCourse Found:");
            System.out.println(course);
        }
    }
}