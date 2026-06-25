package model;

public class Athlete {
    private int athleteId;
    private String name;
    private int age;
    private String sport;
    private double performanceScore;

    public Athlete(int athleteId, String name, int age, String sport, double performanceScore) {
        this.athleteId = athleteId;
        this.name = name;
        this.age = age;
        this.sport = sport;
        this.performanceScore = performanceScore;
    }

    public int getAthleteId() {
        return athleteId;
    }

    public String getName() {
        return name;
    }

    public String getSport() {
        return sport;
    }
    
    public double getPerformanceScore() {
        return performanceScore;
    }

    public int getAge() {
        return age;
    }
    
    public void setPerformanceScore(double performanceScore) {
        this.performanceScore = performanceScore;
    }

    public String toString() {
        return "ID: " + athleteId + ", Name: " + name +
                ", Age: " + age + ", Sport: " + sport +
                ", Score: " + performanceScore;
    }
}