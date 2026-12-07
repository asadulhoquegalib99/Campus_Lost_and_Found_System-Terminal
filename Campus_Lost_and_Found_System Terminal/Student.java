public class Student extends User {
    private String studentId;

    public Student(String username, String password, String fullName, String email, String phone, String studentId) {
        super(username, password, fullName, email, phone);
        this.studentId = studentId;
    }

    public String getStudentId() { return studentId; }
}