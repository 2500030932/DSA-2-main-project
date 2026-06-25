package model;

public class Performance {
    private int athleteId;
    private int season;
    private int score;

    public Performance(int athleteId, int season, int score) {
        this.athleteId = athleteId;
        this.season = season;
        this.score = score;
    }

    public int getAthleteId() {
        return athleteId;
    }

    public int getSeason() {
        return season;
    }

    public int getScore() {
        return score;
    }

    @Override
    public String toString() {
        return "Athlete ID: " + athleteId +
                ", Season: " + season +
                ", Score: " + score;
    }
}