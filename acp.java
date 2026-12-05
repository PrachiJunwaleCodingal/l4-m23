public class acp {

    public static void main(String[] args) {
        String name = "Aarav Sharma", sem = "Semester 4";
        String[] subjects = {"Java", "DBMS", "OS", "Networks"};
        int[] marks = {88, 76, 91, 82};
        int total = 0;

        System.out.println("=== REPORT CARD ===");
        System.out.println("Name: " + name + " | " + sem + "\n-------------------");

        for (int i = 0; i < subjects.length; i++) {
            System.out.println(subjects[i] + "\t: " + marks[i]);
            total += marks[i];
        }

        double pct = total / (double) subjects.length;
        String grade = (pct >= 80) ? "A" : (pct >= 60) ? "B" : (pct >= 40) ? "C" : "F";

        System.out.println("-------------------");
        System.out.printf("Total: %d | Percentage: %.1f%% | Grade: %s\n", total, pct, grade);
    }
}

