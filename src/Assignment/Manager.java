package Assignment;


import java.util.Scanner;

public class Manager {

    public static void main(String[] args) {

        DBManager dbManager = new DBManager();
        CompetitorList competitorList = new CompetitorList();

        // ---------- Load competitors from database ----------
        for (Competitor c : dbManager.selectAllCompetitors()) {
            competitorList.addCompetitor(c);
        }

        // ---------- Competitor Table ----------
        System.out.println("COMPETITOR TABLE");
        System.out.println("---------------------------------------------");

        for (Competitor c : competitorList.getAllCompetitors()) {
            System.out.println(
                c.getCompetitorID() + "  " +
                c.getName().getFullName() + "  " +
                c.getLevel() + "  " +
                c.getOverallScore()
            );
        }

        // ---------- Top Performer ----------
        System.out.println("\nTOP PERFORMER");
        System.out.println("---------------------------------------------");

        Competitor top = competitorList.getTopPerformer();
        if (top != null) {
            System.out.println(top.getFullDetails());
        }

        // ---------- Statistics ----------
        System.out.println("\nSTATISTICAL SUMMARY");
        System.out.println("---------------------------------------------");

        System.out.println("Total competitors: " +
                competitorList.getTotalCompetitors());

        int[] freq = competitorList.getScoreFrequency();
        System.out.println("Score frequency:");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Score " + i + ": " + freq[i]);
        }

        // ---------- User Input ----------
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter Competitor ID: ");

        int id = sc.nextInt();
        Competitor found = dbManager.selectCompetitor(id);

        if (found != null) {
            System.out.println(found.getShortDetails());
        } else {
            System.out.println("Invalid Competitor ID");
        }

        sc.close();
    }
}

