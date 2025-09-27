import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

public class Course<T extends Lesson> {
    private static int counter = 1;
    private int id;
    private String name;

    private List<Integer> studentIds = new ArrayList<>();
    private List<Integer> teacherIds = new ArrayList<>();
    private ArrayList<T> lessons = new ArrayList<>();

    private TreeMap<Integer, Grade> grades = new TreeMap<>();

    public Course(String name) {
        this.id = counter++;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }

    public List<Integer> getStudentIds() { return studentIds; }
    public List<Integer> getTeacherIds() { return teacherIds; }
    public ArrayList<T> getLessons() { return lessons; }
    public TreeMap<Integer, Grade> getGrades() { return grades; }

    public void addStudent(int studentId) {
        if (!studentIds.contains(studentId)) studentIds.add(studentId);
    }
    public void removeStudent(int studentId) { studentIds.remove((Integer)studentId); }

    public void addTeacher(int teacherId) {
        if (!teacherIds.contains(teacherId)) teacherIds.add(teacherId);
    }
    public void removeTeacher(int teacherId) { teacherIds.remove((Integer)teacherId); }

    public void addLesson(T lesson) { lessons.add(lesson); }

    public void setGrade(int studentId, double score) {
        grades.put(studentId, new Grade(studentId, score));
    }

    public double averageGrade() {
        if (grades.isEmpty()) return 0;
        double sum = 0;
        for (Grade g : grades.values()) sum += g.getScore();
        return sum / grades.size();
    }

    @Override
    public String toString() {
        return "[" + id + "] " + name + " (oquvchilar: " + studentIds.size() + ", darslar: " + lessons.size() + ")";
    }
}
