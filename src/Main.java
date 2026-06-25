import java.util.ArrayList;
import java.util.Scanner;

import analytics.SegmentTree;
import dp.LIS;
import model.Athlete;
import service.SportsAnalyticsService;
import sorting.QuickSortRanking;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SportsAnalyticsService service = new SportsAnalyticsService();

        while (true) {

            System.out.println("\n========== SPORTS ANALYTICS SYSTEM ==========");
            System.out.println("1. Add Athlete");
            System.out.println("2. Search Athlete by ID");
            System.out.println("3. Display All Athletes");
            System.out.println("4. Quick Sort Athlete Rankings");
            System.out.println("5. Segment Tree Performance Analytics");
            System.out.println("6. Athlete Improvement Trend");
            System.out.println("7. Delete Athlete");
            System.out.println("8. Display Athletes by Sport");
            System.out.println("9. Sport-wise Statistics");
            System.out.println("10. Generate Report");
            System.out.println("11. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Athlete ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Sport: ");
                    String sport = sc.nextLine();

                    System.out.print("Enter Performance Score: ");
                    double score = sc.nextDouble();

                    service.addAthlete(new Athlete(id, name, age, sport, score));
                    break;

                case 2:
                    System.out.print("Enter Athlete ID to Search: ");
                    int searchId = sc.nextInt();
                    service.searchAthlete(searchId);
                    break;

                case 3:
                    service.displayAthletes();
                    break;

                case 4:
                    ArrayList<Athlete> quickList = service.getAthletes();

                    if (quickList.isEmpty()) {
                        System.out.println("No Athletes Available");
                    } else {
                        QuickSortRanking sorter = new QuickSortRanking();
                        sorter.sort(quickList, 0, quickList.size() - 1);

                        System.out.println("\nAthlete Rankings using Quick Sort:");
                        for (Athlete a : quickList) {
                            System.out.println(a);
                        }
                    }
                    break;

                case 5:
                    System.out.print("Enter number of seasons: ");
                    int n = sc.nextInt();

                    int[] seasonScores = new int[n];

                    for (int i = 0; i < n; i++) {
                        System.out.print("Enter score for season " + (i + 1) + ": ");
                        seasonScores[i] = sc.nextInt();
                    }

                    SegmentTree st = new SegmentTree(seasonScores);

                    System.out.print("Enter start index: ");
                    int l = sc.nextInt();

                    System.out.print("Enter end index: ");
                    int r = sc.nextInt();

                    System.out.println("Total Performance Score = " + st.rangeSum(l, r));

                    System.out.print("Enter index to update: ");
                    int index = sc.nextInt();

                    System.out.print("Enter new score: ");
                    int newScore = sc.nextInt();

                    st.update(index, newScore);

                    System.out.println("After Update Total Score = " + st.rangeSum(l, r));
                    break;

                case 6:
                    System.out.print("Enter number of performance scores: ");
                    int size = sc.nextInt();

                    int[] lisScores = new int[size];

                    for (int i = 0; i < size; i++) {
                        System.out.print("Enter score " + (i + 1) + ": ");
                        lisScores[i] = sc.nextInt();
                    }

                    LIS lis = new LIS();
                    System.out.println("Improvement Trend Length = " + lis.findLIS(lisScores));
                    break;

                case 7:
                    System.out.print("Enter Athlete ID to Delete: ");
                    int deleteId = sc.nextInt();
                    service.deleteAthlete(deleteId);
                    break;

                case 8:
                    sc.nextLine();
                    System.out.print("Enter Sport/Game Category: ");
                    String category = sc.nextLine();
                    service.displayBySport(category);
                    break;

                case 9:
                    service.sportWiseStatistics();
                    break;
                    
                case 10:
                    service.generateReport();
                    break;

                case 11:
                    System.out.println("Thank You");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}