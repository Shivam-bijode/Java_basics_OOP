public class Main {

    public static void main(String[] args) {

        Student student = new Student(
                "Aman", 20, 101,
                new int[]{85, 78, 90}
        );

        Teacher teacher = new Teacher(
                "Neha", 35, "Java"
        );

        student.setName("Aman Sharma");

        System.out.println(
                "Student Name: " + student.getName()
        );

        Person[] people = {student, teacher};

        System.out.println("\n--- Person Details ---");

        for (Person person : people) {
            person.displayDetails();
            System.out.println("----------------");
        }
    }
}
