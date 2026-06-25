package util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import avl.StudentAVL;
import bst.CourseBST;
import graph.Graph;
import model.Course;
import model.Student;

public class CSVLoader {

    // LOAD STUDENT LIST
    public static List<Student> loadStudentList(String file)
            throws Exception {

        List<Student> students = new ArrayList<>();

        BufferedReader br =
                new BufferedReader(
                        new FileReader(file));

        br.readLine();

        String line;

        while ((line = br.readLine()) != null) {

            String[] data = line.split(",");

            Student s = new Student(
                    Integer.parseInt(data[0]),
                    data[1],
                    data[2],
                    Double.parseDouble(data[3]));

            students.add(s);
        }

        br.close();

        return students;
    }

    // LOAD STUDENTS
    public static void loadStudents(
            String file,
            StudentAVL avl)
            throws Exception {

        BufferedReader br =
                new BufferedReader(
                        new FileReader(file));

        br.readLine();

        String line;

        while ((line = br.readLine()) != null) {

            String[] data = line.split(",");

            Student s = new Student(
                    Integer.parseInt(data[0]),
                    data[1],
                    data[2],
                    Double.parseDouble(data[3]));

            avl.insert(s);
        }

        br.close();
    }

    // LOAD COURSES
    public static void loadCourses(
            String file,
            CourseBST bst)
            throws Exception {

        BufferedReader br =
                new BufferedReader(
                        new FileReader(file));

        br.readLine();

        String line;

        while ((line = br.readLine()) != null) {

            String[] data = line.split(",");

            Course c = new Course(
                    Integer.parseInt(data[0]),
                    data[1],
                    Integer.parseInt(data[2]),
                    Integer.parseInt(data[3]),
                    Integer.parseInt(data[4]));

            bst.insert(c);
        }

        br.close();
    }

    // LOAD COURSE GRAPH
    public static void loadCourseGraph(
            String file,
            Graph graph)
            throws Exception {

        BufferedReader br =
                new BufferedReader(
                        new FileReader(file));

        br.readLine();

        String line;

        while ((line = br.readLine()) != null) {

            String[] data = line.split(",");

            int courseId =
                    Integer.parseInt(data[0]);

            int prerequisite =
                    Integer.parseInt(data[3]);

            if (prerequisite == 0) {

                graph.addVertex(courseId);

            } else {

                graph.addEdge(prerequisite, courseId);
            }
        }

        br.close();
    }
}