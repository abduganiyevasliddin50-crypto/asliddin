import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

public class Database {
    public static HashMap<Integer, Student> students = new HashMap<>();
    public static HashMap<Integer, Teacher> teachers = new HashMap<>();
    public static ArrayList<Course<? extends Lesson>> courses = new ArrayList<>();
    public static ArrayList<Lesson> lessons = new ArrayList<>(); // general pool if needed
    public static TreeMap<String, Lesson> scheduleMap = new TreeMap<>();
    public static HashMap<Integer, Payment> payments = new HashMap<>();

  public static int studentIdCounter = 1;
    public static int teacherIdCounter = 1;
    public static int paymentIdCounter = 1;
}
