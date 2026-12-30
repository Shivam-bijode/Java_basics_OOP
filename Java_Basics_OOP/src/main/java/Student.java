public class Student extends Person {

    private int rollNumber;
    private int[] marks;

    public Student(String name, int age, int rollNumber, int[] marks) {
        super(name, age);
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }

    public int[] getMarks() {
        return marks.clone();
    }

    public void setMarks(int[] marks) {
        this.marks = marks.clone();
    }

    public double calculateAverage() {
        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        if (marks.length == 0) {
            return 0;
        }

        return (double) total / marks.length;
    }

    public String getGrade() {
        double average = calculateAverage();

        if (average >= 80) {
            return "A";
        } else if (average >= 60) {
            return "B";
        } else if (average >= 40) {
            return "C";
        } else {
            return "Fail";
        }
    }

    @Override
    public void displayDetails() {
        System.out.println("Student: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Average: " + calculateAverage());
        System.out.println("Grade: " + getGrade());
    }
}
