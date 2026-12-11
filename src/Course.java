public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;
    public Course(String courseName, String instructor, int size){
    this.courseName = courseName;
    this.instructor = instructor;
    this.students = new Student[size];
    }
}