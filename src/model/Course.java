package model;

public class Course {

    private int courseId;
    private String courseName;
    private int credits;

    private int prerequisite;
    private int weight;

    public Course(int courseId,
                  String courseName,
                  int credits,
                  int prerequisite,
                  int weight) {

        this.courseId = courseId;
        this.courseName = courseName;
        this.credits = credits;
        this.prerequisite = prerequisite;
        this.weight = weight;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getCredits() {
        return credits;
    }

    public int getPrerequisite() {
        return prerequisite;
    }

    public int getWeight() {
        return weight;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public void setPrerequisite(int prerequisite) {
        this.prerequisite = prerequisite;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    @Override
    public String toString() {

        return courseId
                + " | "
                + courseName
                + " | Credits: "
                + credits
                + " | Prerequisite: "
                + prerequisite
                + " | Weight: "
                + weight;
    }
}