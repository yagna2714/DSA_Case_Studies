
import java.util.*;

public class SurgeryScheduler {

    static int comparisons = 0;

    static class Surgery {
        String name;
        int start, end;
        Surgery(String name, int start, int end) {
            this.name = name; this.start = start; this.end = end;
        }
    }

    static List<Surgery> activitySelection(Surgery[] surgeries) {
        Arrays.sort(surgeries, (a, b) -> {
            comparisons++;
            return a.end - b.end;
        });
        List<Surgery> selected = new ArrayList<>();
        selected.add(surgeries[0]);
        int lastEnd = surgeries[0].end;
        for (int i = 1; i < surgeries.length; i++) {
            comparisons++;
            if (surgeries[i].start >= lastEnd) {
                selected.add(surgeries[i]);
                lastEnd = surgeries[i].end;
            }
        }
        return selected;
    }

    static void displaySchedule(Surgery[] surgeries, String title) {
        System.out.println(title);
        System.out.printf("%-28s %-10s %-10s%n",
                          "Surgery", "Start", "End");
        System.out.println("--------------------------------------------------");
        for (Surgery s : surgeries)
            System.out.printf("%-28s %-10d %-10d%n",
                              s.name, s.start, s.end);
        System.out.println("--------------------------------------------------");
    }

    public static void main(String[] args) {
        Surgery[] surgeries = {
            new Surgery("Appendectomy",         8,  9),
            new Surgery("Hip Replacement",      9, 12),
            new Surgery("Cataract Surgery",     9, 10),
            new Surgery("Heart Bypass",        10, 14),
            new Surgery("Knee Arthroscopy",    10, 11),
            new Surgery("Tonsillectomy",       11, 12),
            new Surgery("Thyroid Surgery",     12, 13),
            new Surgery("Laparoscopy",         13, 15),
        };

        displaySchedule(surgeries, "All Scheduled Surgeries:");

        List<Surgery> selected = activitySelection(surgeries);

        System.out.println("\nOptimized OT Schedule (Max Non-Overlapping Surgeries):");
        System.out.printf("%-28s %-10s %-10s%n",
                          "Surgery", "Start", "End");
        System.out.println("--------------------------------------------------");
        for (Surgery s : selected)
            System.out.printf("%-28s %-10d %-10d%n",
                              s.name, s.start, s.end);
        System.out.println("--------------------------------------------------");

        System.out.println("\nTotal Surgeries Selected : " + selected.size());
        System.out.println("Total Comparisons        : " + comparisons);
        
    }
}
