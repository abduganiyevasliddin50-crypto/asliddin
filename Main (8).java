import java.util.*;

public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        seedDemoData();

        while (true) {
            System.out.println("\n--- SmartSchool CRM ---");
            System.out.println("1. Users (Oquvchilar/Ustozlar)");
            System.out.println("2. Kurslar & Darslar");
            System.out.println("3. Jadval");
            System.out.println("4. Baxolar va Davomad");
            System.out.println("5. Tolo'vlar");
            System.out.println("6. Hisobot");
            System.out.println("7. Chiqish");
            System.out.print("Tanlov: ");
            int ch = readInt();

            switch (ch) {
                case 1 -> usersMenu();
                case 2 -> coursesMenu();
                case 3 -> scheduleMenu();
                case 4 -> gradesAttendanceMenu();
                case 5 -> paymentsMenu();
                case 6 -> reportsMenu();
                case 7 -> { System.out.println("Hayir!"); return; }
                default -> System.out.println("Invalid");
            }
        }
    }

    static void usersMenu() {
        while (true) {
            System.out.println("\n--- Users Menu ---");
            System.out.println("1. Oquvchi qoshish\n2. Oquvchi haydash\n3. Oquvchilar royxati\n4. Ustoz qoshish\n5. Ustoz boshatish\n6. Ustozlar royxati\n7. Orqaga");
            int ch = readInt();
            if (ch == 1) addStudent();
            else if (ch == 2) removeStudent();
            else if (ch == 3) listStudents();
            else if (ch == 4) addTeacher();
            else if (ch == 5) removeTeacher();
            else if (ch == 6) listTeachers();
            else break;
        }
    }

    static void coursesMenu() {
        while (true) {
            System.out.println("\n--- Courses Menu ---");
            System.out.println("1. Kurs yaratish\n2. Kurs ochirish\n3. Kurslar royxati\n4. Oquchini kursga yozish\n5. Ustozni kursga yozish\n6. Kursga dars qoshish\n7. Kurs detallarini korish\n8. Orqaga");
            int ch = readInt();
            if (ch == 1) createCourse();
            else if (ch == 2) deleteCourse();
            else if (ch == 3) listCourses();
            else if (ch == 4) addStudentToCourse();
            else if (ch == 5) addTeacherToCourse();
            else if (ch == 6) addLessonToCourse();
            else if (ch == 7) viewCourseDetails();
            else break;
        }
    }

    static void scheduleMenu() {
        while (true) {
            System.out.println("\n--- Jadval Menu ---");
            System.out.println("1. Jadvalga dars qoshish");
            System.out.println("2. Jadvaldan dars ochirish");
            System.out.println("3. Jadvalni korish ");
            System.out.println("4. Orqaga");
            int ch = readInt();
            if (ch == 1) addToSchedule();
            else if (ch == 2) removeFromSchedule();
            else if (ch == 3) printSchedule();
            else break;
        }
    }

    static void gradesAttendanceMenu() {
        while (true) {
            System.out.println("\n--- Baholar & Davomad ---");
            System.out.println("1. Baho qoyish");
            System.out.println("2. kurs uchun o'rtacha ko'rsatish");
            System.out.println("3. ishtirokini belgilang ");
            System.out.println("4. dars davomatini ko'rsatish");
            System.out.println("5. Orqaga");
            int ch = readInt();
            if (ch == 1) setGrade();
            else if (ch == 2) showCourseAverage();
            else if (ch == 3) markAttendance();
            else if (ch == 4) showLessonAttendance();
            else break;
        }
    }

    static void paymentsMenu() {
        while (true) {
            System.out.println("\n--- Tolovlar ---");
            System.out.println("1. Oquvchi uchun tolov qilish");
            System.out.println("2. Tolovlar jadvali");
            System.out.println("3. Orqaga");
            int ch = readInt();
            if (ch == 1) addPayment();
            else if (ch == 2) listPayments();
            else break;
        }
    }

    static void reportsMenu() {
        System.out.println("\n--- Hisobotlar ---");
        System.out.print("Hisobot uchun oquvchini id kiriting: ");
        int sid = readInt();
        Report.printStudentReport(sid);
    }

    static void addStudent() {
        System.out.print("Ismi: "); String name = sc.nextLine();
        System.out.print("Email: "); String email = sc.nextLine();
        int id = Database.studentIdCounter++;
        Student s = new Student(id, name, email);
        Database.students.put(id, s);
        System.out.println("Qoshilgan oquvchi: " + s);
    }

    static void removeStudent() {
        System.out.print("(Oquvchini ochirish) id : "); int id = readInt();
        if (Database.students.remove(id) != null) System.out.println("Ochirildi.");
        else System.out.println("Topilmadi.");
    }

    static void listStudents() {
        System.out.println("Oquvchilar:");
        if (Database.students.isEmpty()) { System.out.println(" yoq"); return; }
        for (Student s : Database.students.values()) System.out.println(s);
    }

    static void addTeacher() {
        System.out.print("Ismi: "); String name = sc.nextLine();
        System.out.print("Email: "); String email = sc.nextLine();
        int id = Database.teacherIdCounter++;
        Teacher t = new Teacher(id, name, email);
        Database.teachers.put(id, t);
        System.out.println("Qoshilgan ustoz: " + t);
    }

    static void removeTeacher() {
        System.out.print("(Ustoz boshatish) id: "); int id = readInt();
        if (Database.teachers.remove(id) != null) System.out.println("Ochirildi!.");
        else System.out.println("Topilmadi.");
    }

    static void listTeachers() {
        System.out.println("Ustozlar:");
        if (Database.teachers.isEmpty()) { System.out.println(" yoq"); return; }
        for (Teacher t : Database.teachers.values()) System.out.println(t);
    }

    static void createCourse() {
        System.out.print("Kurs nomi: "); String name = sc.nextLine();
        Course<Lesson> c = new Course<>(name);
        Database.courses.add(c);
        System.out.println("yaratildi: " + c);
    }

    static void deleteCourse() {
        listCourses();
        System.out.print("(Kurs ochirish) id: "); int id = readInt();
        Course<? extends Lesson> found = findCourseById(id);
        if (found != null) { Database.courses.remove(found); System.out.println("Ochirildi."); }
        else System.out.println("topilmadi.");
    }

    static void listCourses() {
        System.out.println("Kurslar:");
        if (Database.courses.isEmpty()) { System.out.println(" yoq"); return; }
        for (Course<? extends Lesson> c : Database.courses) System.out.println(c);
    }

    static Course<? extends Lesson> findCourseById(int id) {
        for (Course<? extends Lesson> c : Database.courses) if (c.getId() == id) return c;
        return null;
    }

    static void addStudentToCourse() {
        listCourses();
        System.out.print("Kurs id: "); int cid = readInt();
        Course<? extends Lesson> c = findCourseById(cid);
        if (c == null) { System.out.println("Kurs yoq"); return; }
        listStudents();
        System.out.print("(Oquvchi qoshish) id: "); int sid = readInt();
        if (!Database.students.containsKey(sid)) { System.out.println("Oquvchi yoq"); return; }
        c.addStudent(sid);
        System.out.println("Qoshilgan oquvchi" + sid + " kursga " + c.getName());
    }

    static void addTeacherToCourse() {
        listCourses();
        System.out.print("Kursni id: "); int cid = readInt();
        Course<? extends Lesson> c = findCourseById(cid);
        if (c == null) { System.out.println("Kurs yoq"); return; }
        listTeachers();
        System.out.print("(Ustoz qoshish) id: "); int tid = readInt();
        if (!Database.teachers.containsKey(tid)) { System.out.println("Ustoz yoq"); return; }
        c.addTeacher(tid);
        System.out.println("Qoshilgan ustoz " + tid + " kursga " + c.getName());
    }

    static void addLessonToCourse() {
        listCourses();
        System.out.print("Kursni id: "); int cid = readInt();
        Course<? extends Lesson> c = findCourseById(cid);
        if (c == null) { System.out.println("Kursni id"); return; }
        System.out.print("Darsni nomi: "); String title = sc.nextLine();
        System.out.print("Dars kuni (e.g. 2025-09-14 10:00): "); String date = sc.nextLine();
        Lesson lesson = new Lesson(title, date);
       ((Course<Lesson>) c).addLesson(lesson);
        Database.lessons.add(lesson);
        System.out.println("Qoshilgan dars " + lesson + " kursga " + c.getName());
    }

    static void viewCourseDetails() {
        listCourses();
        System.out.print("Kursni id: "); int cid = readInt();
        Course<? extends Lesson> c = findCourseById(cid);
        if (c == null) { System.out.println("Kurs yoq"); return; }
        System.out.println("Kurs: " + c.getName());
        System.out.println("Oquchilar kursda: ");
        for (Integer sid : c.getStudentIds()) {
            Student s = Database.students.get(sid);
            System.out.println(" - " + (s == null ? ("[yetmayotgan] id:" + sid) : s));
        }
        System.out.println("Kursdagi ustozlar:");
        for (Integer tid : c.getTeacherIds()) {
            Teacher t = Database.teachers.get(tid);
            System.out.println(" - " + (t == null ? ("[yetmayotgan] id:" + tid) : t));
        }
        System.out.println("Darslar:");
        for (Lesson l : c.getLessons()) System.out.println("  " + l);
        System.out.println("Baholar:");
        for (Grade g : c.getGrades().values()) {
            Student s = Database.students.get(g.getStudentId());
            System.out.println("  " + (s == null ? "oquvchi:" + g.getStudentId() : s.getName()) + " -> " + g.getScore());
        }
    }

    static void addToSchedule() {
        System.out.print("Malumotlar (e.g. 2025-09-14 10:00): "); String key = sc.nextLine();
        System.out.print("Dars nomi: "); String title = sc.nextLine();
        Lesson l = new Lesson(title, key);
        Database.scheduleMap.put(key, l);
        Database.lessons.add(l);
        System.out.println("Jadvalga qoshildi: " + key + " -> " + l);
    }

    static void removeFromSchedule() {
        System.out.print("ochirish uchun malumot: "); String key = sc.nextLine();
        if (Database.scheduleMap.remove(key) != null) System.out.println("Ochirildi.");
        else System.out.println("topilmadi.");
    }

    static void printSchedule() {
        if (Database.scheduleMap.isEmpty()) { System.out.println("Jadval bo'sh."); return; }
        System.out.println("--- Jadval ---");
        for (Map.Entry<String, Lesson> e : Database.scheduleMap.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
    }

    static void setGrade() {
        listCourses();
        System.out.print("Kursni id: "); int cid = readInt();
        Course<? extends Lesson> c = findCourseById(cid);
        if (c == null) { System.out.println("Kurs yoq"); return; }
        listStudents();
        System.out.print("Oquvchini id: "); int sid = readInt();
        if (!Database.students.containsKey(sid)) { System.out.println("Oquvchi yoq"); return; }
        System.out.print("Ball (0-100): "); double score = readDouble();
        c.setGrade(sid, score);
        System.out.println("Baholar toplami.");
    }

    static void showCourseAverage() {
        listCourses();
        System.out.print("Kursni id: "); int cid = readInt();
        Course<? extends Lesson> c = findCourseById(cid);
        if (c == null) { System.out.println("Kurs yoq"); return; }
        System.out.println("Ortacha: " + c.averageGrade());
    }

    static void markAttendance() {
        listCourses();
        System.out.print("Kursni id: "); int cid = readInt();
        Course<? extends Lesson> c = findCourseById(cid);
        if (c == null) { System.out.println("Kurs yoq!"); return; }
        if (c.getLessons().isEmpty()) { System.out.println("Kursda dars yoq!."); return; }
        System.out.println("Darslar:");
        for (Lesson l : c.getLessons()) System.out.println(l);
        System.out.print("belgilash uchun dars id: "); int lid = readInt();
        Lesson lesson = null;
        for (Lesson l : c.getLessons()) if (l.getId() == lid) lesson = l;
        if (lesson == null) { System.out.println("Dars yoq"); return; }
        listStudents();
        System.out.print("Hozirni belgilash uchun oquvchi id: "); int sid = readInt();
        if (!Database.students.containsKey(sid)) { System.out.println("Oquvchi yoq"); return; }
        lesson.markAttendance(sid);
        System.out.println("Belgilandi.");
    }

    static void showLessonAttendance() {
        listCourses();
        System.out.print("Kursni id: "); int cid = readInt();
        Course<? extends Lesson> c = findCourseById(cid);
        if (c == null) { System.out.println("Kurs yoq!"); return; }
        System.out.println("Darslar:");
        for (Lesson l : c.getLessons()) System.out.println(l);
        System.out.print("Dars id: "); int lid = readInt();
        for (Lesson l : c.getLessons()) {
            if (l.getId() == lid) {
                System.out.println("Darsga qatnashish " + l + ": " + l.getAttendance());
                return;
            }
        }
        System.out.println("topilmadi!.");
    }

    static void addPayment() {
        listStudents();
        System.out.print("Oquvchini id: "); int sid = readInt();
        Student s = Database.students.get(sid);
        if (s == null) { System.out.println("Oquvchi yoq"); return; }
        System.out.print("miqdori: "); double amt = readDouble();
        System.out.print("Sana qatori: "); String date = sc.nextLine();
        Payment p = new Payment(sid, amt, date);
        Database.payments.put(p.getId(), p);
        s.addPayment(amt);
        System.out.println("Tolov qilindi: " + p);
    }

    static void listPayments() {
        if (Database.payments.isEmpty()) { System.out.println("Tolov yoq!."); return; }
        for (Payment p : Database.payments.values()) System.out.println(p);
    }

    static int readInt() {
        try {
            String line = sc.nextLine().trim();
            return Integer.parseInt(line);
        } catch (Exception e) {
            return -1;
        }
    }
    static double readDouble() {
        try {
            String line = sc.nextLine().trim();
            return Double.parseDouble(line);
        } catch (Exception e) {
            return 0;
        }
    }

    static void seedDemoData() {
        Student s1 = new Student(Database.studentIdCounter++, "Alice", "alice@example.com");
        Student s2 = new Student(Database.studentIdCounter++, "Bob", "bob@example.com");
        Database.students.put(s1.getId(), s1);
        Database.students.put(s2.getId(), s2);

        Teacher t1 = new Teacher(Database.teacherIdCounter++, "Professor X", "prof@example.com");
        Database.teachers.put(t1.getId(), t1);

        Course<Lesson> c = new Course<>("Java Basics");
        c.addStudent(s1.getId());
        c.addStudent(s2.getId());
        c.addTeacher(t1.getId());

        Lesson l1 = new Lesson("Intro", "2025-09-20 10:00");
        Lesson l2 = new Lesson("Collections", "2025-09-22 12:00");
        c.addLesson(l1);
        c.addLesson(l2);

        Database.courses.add(c);

        Database.scheduleMap.put(l1.getDate(), l1);
        Database.scheduleMap.put(l2.getDate(), l2);
    }
}
