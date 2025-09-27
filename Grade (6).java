public class Grade {
    private int studentId;
    private double score;

    public Grade(int studentId, double score) {
        this.studentId = studentId;
        this.score = score;
    }

    public int getStudentId() { return studentId; }
    public double getScore() { return score; }
    public void setScore(double score) { this.score = score; }
}
