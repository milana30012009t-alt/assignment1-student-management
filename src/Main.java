public class Main {
    public static void main(String[] args) {
        // Create 5 students
        Student[] students = new Student[5];
        students[0] = new Student("Aigerim", "B002", "BigData");
        students[1] = new Student("Daria", "S011", "Software Engineering");
        students[2] = new Student("Violetta", "S012", "Software Engineering");
        students[3] = new Student("Vlad", "C000", "CyberSecurity");
        students[4] = new Student("Karina", "B003", "BigData");
        // Change GPA and credits
        students[0].updateGPA(2.7);
        students[1].updateGPA(3.2);
        students[2].updateGPA(3.9);
        students[3].updateGPA(3.8);
        students[4].updateGPA(3.5);
        students[0].addCredits(30);
        students[1].addCredits(32);
        students[2].addCredits(9);
        students[3].addCredits(35);
        students[4].addCredits(29);

        System.out.println("=== All students ===");
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println("=== Course ===");
        // Create course and add students
        Course course = new Course("OOP", "Nurbolat", 5);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }
        System.out.println(course);
        System.out.println("Highest credits: " + course.highestCreditStudent());
        System.out.println("Average GPA: " + course.courseAverageGPA());
        System.out.println("=== Array processing ===");
        System.out.println("Top student (GPA): " + getTopStudent(students));
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
        // Show error handling
        System.out.println("=== Error handling ===");
        course.addStudent(students[0], 10);
        students[0].updateGPA(5.0);
        students[0].addCredits(-10);
        System.out.println("After invalid input: " + students[0]);
    }

    // Sum of credits of all students
    public static int totalCredits(Student[] arr) {
        int summa = 0;
        for (Student s : arr) {
            summa += s.getCredits();
        }
        return summa;
    }

    // Counts students with GPA 3.5 or higher
    public static int countHonors(Student[] arr) {
        int count = 0;
        for (Student s : arr) {
            if (s.isHonors() == true) {
                count++;
            }
        }
        return count;
    }

    // Finds the student with the highest GPA
    public static Student getTopStudent(Student[] arr) {
        Student best = null;
        for (Student s : arr) {
            if (s != null) {
                if (best == null || s.getGpa() > best.getGpa()) {
                    best = s;
                }
            }
        }
        return best;
    }
}
