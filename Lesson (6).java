import java.util.HashSet;

public class Lesson {
    private static int counter = 1;
    private int id;
    private String title;
    private String date;
    private HashSet<Integer> attendance = new HashSet<>();

    public Lesson(String title, String date) {
        this.id = counter++;
        this.title = title;
        this.date = date;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDate() { return date; }
    public HashSet<Integer> getAttendance() { return attendance; }

    public void markAttendance(int studentId) { attendance.add(studentId); }
    public void unmarkAttendance(int studentId) { attendance.remove(studentId); }

    @Override
    public String toString() {
        return "[" + id + "] " + title + " at " + date + " (att: " + attendance.size() + ")";
    }
}
