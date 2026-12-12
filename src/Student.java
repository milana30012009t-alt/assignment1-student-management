public class Student {
    // Student data (private for encapsulation)
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    // Creates a student, GPA and credits start from 0
    public Student(String name, String id, String major) {
        this.name = name;
        this.id = id;
        this.major = major;
        this.gpa = 0.0;
        this.credits = 0;
    }

    // Getters and setters (setters check the data)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            System.out.println("Error - Invalid Name: " + name);
            return;
        }
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa < 0 || gpa > 4) {
            System.out.println("Error - Invalid GPA: " + gpa);
            return;
        }
        this.gpa = gpa;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        if (credits < 0) {
            System.out.println("Error - Invalid Credits: " + credits);
            return;
        }
        this.credits = credits;
    }

    // Adds credits (only positive numbers)
    public void addCredits(int c) {
        if (c <= 0) {
            System.out.println("Error - Invalid Credits: " + c);
            return;
        }
        credits += c;
    }

    // Sets a new GPA if it is between 0 and 4
    public void updateGPA(double newGPA) {
        if (newGPA < 0 || newGPA > 4) {
            System.out.println("Error - Invalid Gpa: " + newGPA);
            return;
        }
        this.gpa = newGPA;
    }

    // Returns true if GPA is 3.5 or higher
    public boolean isHonors() {
        return gpa >= 3.5;
    }

    // Returns all student info as text
    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", id='" + id + '\'' +
                ", major='" + major + '\'' +
                ", gpa=" + gpa +
                ", credits=" + credits +
                '}';
    }
}
