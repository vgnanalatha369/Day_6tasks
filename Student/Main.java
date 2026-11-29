public class Main {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        // Creating Student objects
        Student s1 = new Student(
            101, "Ravi", 20, "CSE", "ravi@gmail.com"
        );

        Student s2 = new Student(
            102, "Priya", 21, "ECE", "priya@gmail.com"
        );

        Student s3 = new Student(
            103, "Arun", 20, "CSE-AI", "arun@gmail.com"
        );

        // Inserting students
        dao.insertStudent(s1);
        dao.insertStudent(s2);
        dao.insertStudent(s3);

        // Displaying all students
        dao.displayStudents();
    }
}