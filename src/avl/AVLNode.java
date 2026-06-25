package avl;

import model.Student;
import util.NodeWrapper;

public class AVLNode implements NodeWrapper {

    public Student student;
    public int height;

    public AVLNode left;
    public AVLNode right;

    public AVLNode(Student student) {
        this.student = student;
        this.height = 1;
    }

    @Override
    public NodeWrapper getLeft() {
        return left;
    }

    @Override
    public NodeWrapper getRight() {
        return right;
    }

    @Override
    public String getValue() {
        return String.valueOf(student.getStudentId());
    }
}