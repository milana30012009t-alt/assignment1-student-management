public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    // Creates a course with an empty array of students
    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[size];
    }

    // Puts a student into the array, checks the index
    public void addStudent(Student s, int index) {
        if (index >= students.length || index < 0) {
            System.out.println("Error - Invalid index: " + index);
            return;
        }
        students[index] = s;
    }

    // Average GPA of all students (skips empty places)
    public double courseAverageGPA() {
        double sumGPA = 0.0;
        int countStudents = 0;
        for (Student s : students) {
            if (s != null) {
                sumGPA += s.getGpa();
                countStudents += 1;
            }
        }
        if (countStudents == 0) {
            return 0;
        }
        return Math.round(sumGPA / countStudents * 100) / 100.0;
    }

    // Finds the student with the most credits
    public Student highestCreditStudent() {
        Student best = null;
        for (Student s : students) {
            if (s != null) {
                if (best == null || s.getCredits() > best.getCredits()) {
                    best = s;
                }
            }
        }
        return best;
    }

    // Returns course info as text
    @Override
    public String toString() {
        return "Course{" +
                "name='" + courseName + '\'' +
                ", instructor='" + instructor + '\'' +
                ", capacity=" + students.length +
                ", averageGPA=" + courseAverageGPA() +
                "}";
    }
}