package model;

public class Match {
    private int matchId;
    private String teamA;
    private String teamB;
    private String date;
    private String venue;

    public Match(int matchId, String teamA, String teamB, String date, String venue) {
        this.matchId = matchId;
        this.teamA = teamA;
        this.teamB = teamB;
        this.date = date;
        this.venue = venue;
    }

    public String toString() {
        return "Match ID: " + matchId + ", " + teamA + " vs " + teamB +
                ", Date: " + date + ", Venue: " + venue;
    }
}