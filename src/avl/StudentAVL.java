package avl;

import java.util.ArrayList;
import java.util.List;

import model.Student;

public class StudentAVL {

    private AVLNode root;

    public void setRoot(AVLNode root) {
        this.root = root;
    }

    public AVLNode getRoot() {
        return root;
    }

    // INSERT
    public void insert(Student student) {
        root = insertRec(root, student);
    }

    private AVLNode insertRec(AVLNode node, Student student) {

        if (node == null)
            return new AVLNode(student);

        if (student.getStudentId() < node.student.getStudentId()) {
            node.left = insertRec(node.left, student);
        }
        else if (student.getStudentId() > node.student.getStudentId()) {
            node.right = insertRec(node.right, student);
        }

        return node;
    }

    // EXISTS
    public boolean exists(int studentId) {
        return exists(root, studentId);
    }

    private boolean exists(AVLNode node, int studentId) {

        if (node == null)
            return false;

        if (node.student.getStudentId() == studentId)
            return true;

        if (studentId < node.student.getStudentId())
            return exists(node.left, studentId);

        return exists(node.right, studentId);
    }

    // SEARCH
    public Student search(int id) {
        return search(root, id);
    }

    private Student search(AVLNode node, int id) {

        if (node == null)
            return null;

        if (node.student.getStudentId() == id)
            return node.student;

        if (id < node.student.getStudentId())
            return search(node.left, id);

        return search(node.right, id);
    }

    // INORDER
    public void inorder() {
        inorderRec(root);
    }

    private void inorderRec(AVLNode node) {

        if (node != null) {

            inorderRec(node.left);

            System.out.println(node.student);

            inorderRec(node.right);
        }
    }

    // DELETE
    public void delete(int id) {
        root = deleteRec(root, id);
    }

    private AVLNode deleteRec(AVLNode root, int id) {

        if (root == null)
            return null;

        if (id < root.student.getStudentId())
            root.left = deleteRec(root.left, id);

        else if (id > root.student.getStudentId())
            root.right = deleteRec(root.right, id);

        else {

            if (root.left == null)
                return root.right;

            if (root.right == null)
                return root.left;

            AVLNode min = minValue(root.right);

            root.student = min.student;

            root.right =
                    deleteRec(
                            root.right,
                            min.student.getStudentId());
        }

        return root;
    }

    private AVLNode minValue(AVLNode node) {

        while (node.left != null)
            node = node.left;

        return node;
    }

    // GET ALL SCORES FOR MODULE 2
    public List<Integer> getScores() {

        List<Integer> scores =
                new ArrayList<>();

        collectScores(root, scores);

        return scores;
    }

    private void collectScores(
            AVLNode node,
            List<Integer> scores) {

        if (node != null) {

            collectScores(node.left, scores);

            scores.add(
                    (int) node.student.getScore());

            collectScores(node.right, scores);
        }
    }

    // SHOW TREE
    public void showTree() {

        if (root == null) {

            System.out.println("Tree is Empty!");
            return;
        }

        System.out.println("\n===== STUDENT BST =====\n");

        printTree(root, "", true);
    }

    private void printTree(
            AVLNode node,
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
                node.student.getStudentId() +
                " (" +
                node.student.getName() +
                ")");

        if (node.left != null) {

            printTree(
                    node.left,
                    prefix + (isTail ? "    " : "│   "),
                    true);
        }
    }
}