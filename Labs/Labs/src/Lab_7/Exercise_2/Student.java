package Lab_7.Exercise_2;

class Student {
    int studentId;
    String name;
    int grade;

    // Constructor to initialize student information.
    public Student(int studentId, String name, int grade) {
        this.studentId = studentId;
        this.name = name;
        this.grade = grade;
    }

    public String toString() {
        return studentId + " - " + name + " - " + grade;
    }
}