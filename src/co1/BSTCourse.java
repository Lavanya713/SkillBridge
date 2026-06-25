package co1;

import model.Course;

public class BSTCourse {

    class Node {
        Course course;
        Node left, right;

        Node(Course course) {
            this.course = course;
        }
    }

    private Node root;

    public void insert(Course course) {
        root = insertRec(root, course);
    }

    private Node insertRec(Node root, Course course) {

        if (root == null)
            return new Node(course);

        if (course.getCourseId() < root.course.getCourseId())
            root.left = insertRec(root.left, course);
        else if (course.getCourseId() > root.course.getCourseId())
            root.right = insertRec(root.right, course);
        else
            System.out.println("Duplicate Course ID not allowed!");

        return root;
    }
    public void displayCourses() {
        inorder(root);
    }

    private void inorder(Node root) {

        if (root != null) {
            inorder(root.left);
            System.out.println(root.course);
            inorder(root.right);
        }
    }
}