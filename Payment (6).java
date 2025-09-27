public class Payment {
    private static int counter = 1;
    private int id;
    private int studentId;
    private double amount;
    private String date;

    public Payment(int studentId, double amount, String date) {
        this.id = counter++;
        this.studentId = studentId;
        this.amount = amount;
        this.date = date;
    }

    public int getId() { return id; }
    public int getStudentId() { return studentId; }
    public double getAmount() { return amount; }
    public String getDate() { return date; }

    @Override
    public String toString() {
        return "[" + id + "] Student:" + studentId + " $" + amount + " on " + date;
    }
}
