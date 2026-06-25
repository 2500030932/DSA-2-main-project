package service;

import java.util.ArrayList;

import model.Athlete;
import model.Team;
import model.Match;
import trees.AthleteAVLTree;
import java.io.FileWriter;
import java.io.IOException;

public class SportsAnalyticsService {

    private ArrayList<Athlete> athletes = new ArrayList<>();
    private ArrayList<Team> teams = new ArrayList<>();
    private ArrayList<Match> matches = new ArrayList<>();

    private AthleteAVLTree avl = new AthleteAVLTree();

    public void addAthlete(Athlete athlete) {

        for (Athlete a : athletes) {
            if (a.getAthleteId() == athlete.getAthleteId()
                    && a.getSport().equalsIgnoreCase(athlete.getSport())) {

                System.out.println("Same Athlete ID already exists in this sport. Duplicate not allowed.");
                return;
            }
        }

        athletes.add(athlete);
        avl.insert(athlete);
        saveAllAthletesToFile();

        System.out.println("Athlete Added Successfully");
        System.out.println("Stored in AVL Tree and athletes.txt file");
    }

    public void searchAthlete(int id) {

        Athlete athlete = avl.search(id);

        if (athlete == null) {
            System.out.println("Athlete Not Found");
        } else {
            System.out.println("Athlete Found using AVL Tree:");
            System.out.println(athlete);
        }
    }

    public void deleteAthlete(int id) {

        boolean removed = false;

        for (int i = 0; i < athletes.size(); i++) {
            if (athletes.get(i).getAthleteId() == id) {
                avl.delete(id);
                athletes.remove(i);
                removed = true;
                break;
            }
        }

        if (removed) {
            saveAllAthletesToFile();
            System.out.println("Athlete Deleted Successfully from AVL Tree and athletes.txt file");
        } else {
            System.out.println("Athlete Not Found");
        }
    }

    public void displayAthletes() {

        if (athletes.isEmpty()) {
            System.out.println("No Athletes Available");
            return;
        }

        System.out.println("\nAthletes in Sorted Order by ID using AVL Tree:");
        avl.inorder();
    }

    public void displayBySport(String sport) {

        boolean found = false;

        System.out.println("\nAthletes in " + sport + ":");

        for (Athlete athlete : athletes) {
            if (athlete.getSport().equalsIgnoreCase(sport)) {
                System.out.println(athlete);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No athletes found in this sport category.");
        }
    }

    public void sportWiseStatistics() {

        if (athletes.isEmpty()) {
            System.out.println("No Athletes Available");
            return;
        }

        ArrayList<String> sports = new ArrayList<>();

        for (Athlete athlete : athletes) {
            String sport = athlete.getSport();

            if (!sports.contains(sport)) {
                sports.add(sport);
            }
        }

        System.out.println("\n===== SPORT-WISE STATISTICS =====");

        for (String sport : sports) {
            int count = 0;

            for (Athlete athlete : athletes) {
                if (athlete.getSport().equalsIgnoreCase(sport)) {
                    count++;
                }
            }

            System.out.println(sport + " : " + count + " athlete(s)");
        }
    }
    
    private void saveAllAthletesToFile() {

        try {
            java.io.File file = new java.io.File("athletes.txt");
            java.io.FileWriter fw = new java.io.FileWriter(file, false);

            for (Athlete athlete : athletes) {
                fw.write(athlete.toString());
                fw.write(System.lineSeparator());
            }

            fw.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public SportsAnalyticsService() {
        loadAthletesFromFile();
    }

    private void loadAthletesFromFile() {

        try {
            java.io.File file = new java.io.File("athletes.txt");

            if (!file.exists()) {
                return;
            }

            java.util.Scanner fileScanner = new java.util.Scanner(file);

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();

                if (line.trim().isEmpty()) {
                    continue;
                }

                Athlete athlete = parseAthlete(line);

                if (athlete != null) {
                    athletes.add(athlete);
                    avl.insert(athlete);
                }
            }

            fileScanner.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Athlete parseAthlete(String line) {

        try {
            // Format:
            // ID: 101, Name: Aravind, Age: 19, Sport: Cricket, Score: 88.0

            String[] parts = line.split(",");

            int id = Integer.parseInt(parts[0].split(":")[1].trim());
            String name = parts[1].split(":")[1].trim();
            int age = Integer.parseInt(parts[2].split(":")[1].trim());
            String sport = parts[3].split(":")[1].trim();
            double score = Double.parseDouble(parts[4].split(":")[1].trim());

            return new Athlete(id, name, age, sport, score);

        } catch (Exception e) {
            return null;
        }
    }
    public void generateReport() {

        if (athletes.isEmpty()) {
            System.out.println("No Athletes Available for Report");
            return;
        }

        double total = 0;
        Athlete top = athletes.get(0);
        double highest = athletes.get(0).getPerformanceScore();
        double lowest = athletes.get(0).getPerformanceScore();

        for (Athlete athlete : athletes) {
            double score = athlete.getPerformanceScore();
            total += score;

            if (score > top.getPerformanceScore()) {
                top = athlete;
            }

            if (score > highest) {
                highest = score;
            }

            if (score < lowest) {
                lowest = score;
            }
        }

        double average = total / athletes.size();

        System.out.println("\n========== SPORTS ANALYTICS REPORT ==========");
        System.out.println("Total Athletes : " + athletes.size());
        System.out.println("Average Score  : " + average);
        System.out.println("Highest Score  : " + highest);
        System.out.println("Lowest Score   : " + lowest);
        System.out.println("Top Performer  : " + top);
        System.out.println("============================================");
    }

    public ArrayList<Athlete> getAthletes() {
        return athletes;
    }
}