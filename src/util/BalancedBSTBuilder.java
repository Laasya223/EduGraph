package util;

import java.util.List;

import avl.AVLNode;
import model.Student;

public class BalancedBSTBuilder {

    public static AVLNode buildBalancedBST(
            List<Student> students,
            int start,
            int end) {

        if(start > end)
            return null;

        int mid = (start + end) / 2;

        AVLNode node =
                new AVLNode(students.get(mid));

        node.left =
                buildBalancedBST(
                        students,
                        start,
                        mid - 1);

        node.right =
                buildBalancedBST(
                        students,
                        mid + 1,
                        end);

        return node;
    }
}