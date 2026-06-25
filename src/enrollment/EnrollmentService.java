package enrollment;

import java.io.*;
import java.util.Scanner;

public class EnrollmentService {

    // ENROLL STUDENT
    public static void enrollStudent() throws IOException {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== ENROLL STUDENT =====");

        System.out.print("Student ID: ");
        int studentId = sc.nextInt();

        System.out.print("Course ID: ");
        int courseId = sc.nextInt();

        FileWriter fw = new FileWriter("enrollments.csv", true);

        fw.write("\n" + studentId + "," + courseId);

        fw.close();

        System.out.println("\nEnrollment Successful!");
    }

    // REMOVE ENROLLMENT
    public static void removeEnrollment() throws IOException {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== REMOVE ENROLLMENT =====");

        System.out.print("Student ID: ");
        int studentId = sc.nextInt();

        System.out.print("Course ID: ");
        int courseId = sc.nextInt();

        BufferedReader br =
                new BufferedReader(
                        new FileReader("enrollments.csv"));

        FileWriter fw =
                new FileWriter("temp.csv");

        String line;

        boolean found = false;

        while ((line = br.readLine()) != null) {

            if (line.trim().isEmpty()) {
                continue;
            }

            if (line.equalsIgnoreCase("StudentID,CourseID")) {
                fw.write(line + "\n");
                continue;
            }

            String[] data = line.split(",");

            if (Integer.parseInt(data[0]) == studentId &&
                Integer.parseInt(data[1]) == courseId) {

                found = true;
                continue;
            }

            fw.write(line + "\n");
        }

        br.close();
        fw.close();

        File oldFile = new File("enrollments.csv");
        File newFile = new File("temp.csv");

        oldFile.delete();
        newFile.renameTo(oldFile);

        if (found)
            System.out.println("\nEnrollment Removed Successfully!");
        else
            System.out.println("\nEnrollment Not Found!");
    }

    // SHOW COURSES OF STUDENT
    public static void showStudentCourses() throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student ID: ");

        int studentId = sc.nextInt();

        BufferedReader br =
                new BufferedReader(
                        new FileReader("enrollments.csv"));

        br.readLine();

        String line;

        int count = 0;

        System.out.println("\nCourses Enrolled:");

        while ((line = br.readLine()) != null) {

            String[] data = line.split(",");

            if (Integer.parseInt(data[0]) == studentId) {

                System.out.println(data[1]);
                count++;
            }
        }

        br.close();

        System.out.println("\nTotal Courses = " + count);
    }

    // SHOW STUDENTS OF COURSE
    public static void showCourseStudents() throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Course ID: ");

        int courseId = sc.nextInt();

        BufferedReader br =
                new BufferedReader(
                        new FileReader("enrollments.csv"));

        br.readLine();

        String line;

        int count = 0;

        System.out.println("\nStudents Enrolled:");

        while ((line = br.readLine()) != null) {

            String[] data = line.split(",");

            if (Integer.parseInt(data[1]) == courseId) {

                System.out.println(data[0]);
                count++;
            }
        }

        br.close();

        System.out.println("\nTotal Students = " + count);
    }
}