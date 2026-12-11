public class Main {
    public static void main(String[] args) {
        Student[] students = new Student[5];
        students[0] = new Student("Aigerim","B002","BigData");
        students[1] = new Student("Daria","S011","Software Engineering");
        students[2] = new Student("Violetta","S012","Software Engineering");
        students[3] = new Student("Diana","C000","CyberSecurity");
        students[4] = new Student("Karina","B003","BigData");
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
        for (Student s : students ){
            System.out.println(s);
        }
        System.out.println("=== Course ===");
        Course course = new Course("OOP", "Nurbolat", 5);
        for(int i = 0; i < students.length; i++){
            course.addStudent(students[i], i);
        }
        System.out.println(course);
        System.out.println("Highest credits: " + course.highestCreditStudent());
        System.out.println("Average GPA: " + course.courseAverageGPA());
    }
}