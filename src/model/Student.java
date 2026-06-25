package model;

public class Student {

    private int studentId;
    private String name;
    private String department;
    private double score;

    public Student(int studentId, String name, String department, double score) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.score = score;
    }
    
    
    public void setName(String name){
        this.name = name;
    }

    public void setDepartment(String department){
        this.department = department;
    }

    public void setScore(double score){
        this.score = score;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getScore() {
        return score;
    }

    @Override
    public String toString() {
        return studentId + " | " + name + " | " + department + " | " + score;
    }
}