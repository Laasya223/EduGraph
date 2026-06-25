package bst;

import model.Course;
import java.util.ArrayList;
import java.util.List;

public class CourseBST {

    private BSTNode root;

    // INSERT
    public void insert(Course course) {
        root = insertRec(root, course);
    }

    private BSTNode insertRec(BSTNode root, Course course) {

        if (root == null)
            return new BSTNode(course);

        if (course.getCourseId() < root.course.getCourseId())
            root.left = insertRec(root.left, course);
        else
            root.right = insertRec(root.right, course);

        return root;
    }

    // SEARCH
    public Course search(int courseId) {
        return search(root, courseId);
    }

    private Course search(BSTNode node, int courseId) {

        if (node == null)
            return null;

        if (node.course.getCourseId() == courseId)
            return node.course;

        if (courseId < node.course.getCourseId())
            return search(node.left, courseId);

        return search(node.right, courseId);
    }

    // EXISTS
    public boolean exists(int courseId) {
        return search(courseId) != null;
    }

    // DELETE
    public void delete(int courseId) {
        root = deleteRec(root, courseId);
    }

    private BSTNode deleteRec(BSTNode root, int courseId) {

        if (root == null)
            return null;

        if (courseId < root.course.getCourseId()) {

            root.left = deleteRec(root.left, courseId);

        } else if (courseId > root.course.getCourseId()) {

            root.right = deleteRec(root.right, courseId);

        } else {

            // No child
            if (root.left == null && root.right == null)
                return null;

            // One child
            if (root.left == null)
                return root.right;

            if (root.right == null)
                return root.left;

            // Two children
            BSTNode min = minValue(root.right);

            root.course = min.course;

            root.right =
                    deleteRec(
                            root.right,
                            min.course.getCourseId());
        }

        return root;
    }

    private BSTNode minValue(BSTNode node) {

        while (node.left != null)
            node = node.left;

        return node;
    }

    // SHOW TREE
    public void showTree() {

        if (root == null) {

            System.out.println("Tree is Empty!");
            return;
        }

        System.out.println("\n===== COURSE BST =====\n");

        printTree(root, "", true);
    }

    private void printTree(BSTNode node,
                           String prefix,
                           boolean isTail) {

        if (node == null)
            return;

        if (node.right != null) {

            printTree(
                    node.right,
                    prefix + (isTail ? "│   " : "    "),
                    false);
        }

        System.out.println(
                prefix +
                (isTail ? "└── " : "┌── ") +
                node.course.getCourseId() +
                " (" +
                node.course.getCourseName() +
                ")");

        if (node.left != null) {

            printTree(
                    node.left,
                    prefix + (isTail ? "    " : "│   "),
                    true);
        }
    }

    // INORDER
    public void inorder() {
        inorderRec(root);
    }

    private void inorderRec(BSTNode root) {

        if (root != null) {

            inorderRec(root.left);

            System.out.println(root.course);

            inorderRec(root.right);
        }
    }
    
    public List<Course> getCourses() {

        List<Course> list =
                new ArrayList<>();

        collectCourses(root,list);

        return list;
    }
    
    private void collectCourses(
            BSTNode node,
            List<Course> list) {

        if(node == null)
            return;

        collectCourses(
                node.left,
                list);

        list.add(node.course);

        collectCourses(
                node.right,
                list);
    }
    
}