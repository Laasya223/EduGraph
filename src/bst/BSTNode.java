package bst;

import model.Course;

public class BSTNode {

    Course course;
    BSTNode left;
    BSTNode right;

    public BSTNode(Course course) {
        this.course = course;
    }
}