package model;

public class Team {
    private int teamId;
    private String teamName;

    public Team(int teamId, String teamName) {
        this.teamId = teamId;
        this.teamName = teamName;
    }

    public int getTeamId() {
        return teamId;
    }

    public String getTeamName() {
        return teamName;
    }

    public String toString() {
        return "Team ID: " + teamId + ", Team Name: " + teamName;
    }
}