public class Report {
    public static void printStudentReport(int studentId) {
        Student s = Database.students.get(studentId);
        if (s == null) {
            System.out.println("Bunday oquvchi yo'q.");
            return;
        }
        System.out.println("===" + s.getName() + "Uchun hisobot"+ " ===");
        System.out.println("ID: " + s.getId());
        System.out.println("Email: " + s.getEmail());
        System.out.println("Balans: $" + s.getBalance());
        System.out.println("Kurslar & Baholar:");
        for (Course<? extends Lesson> c : Database.courses) {
            if (c.getStudentIds().contains(studentId)) {
                System.out.print(" - " + c.getName() + ": ");
                Grade g = c.getGrades().get(studentId);
                System.out.println(g == null ? "baho yoq" : g.getScore());
            }
        }
        System.out.println("Tolovlar:");
        for (Payment p : Database.payments.values()) {
            if (p.getStudentId() == studentId) System.out.println("  " + p);
        }
    }
}
