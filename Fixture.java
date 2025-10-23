package java158;

import java.time.LocalDate;
import java.time.LocalTime;

public class Fixture extends Entity {
    private LocalDate date;
    private LocalTime time;
    private String venue;
    private Team homeTeam;
    private Team awayTeam;
    private String status;
    
    public Fixture(String fixtureId, LocalDate date, LocalTime time, String venue, Team homeTeam, Team awayTeam) {
        super(fixtureId);
        this.date = date;
        this.time = time;
        this.venue = venue;
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.status = "SCHEDULED";
    }
    
    public LocalDate getDate() { return date; }
    public LocalTime getTime() { return time; }
    public String getVenue() { return venue; }
    public Team getHomeTeam() { return homeTeam; }
    public Team getAwayTeam() { return awayTeam; }
    public String getStatus() { return status; }
    
    public void setStatus(String status) { this.status = status; }
    
    public boolean hasTeamConflict(Team team) {
        return homeTeam.equals(team) || awayTeam.equals(team);
    }
    
    public String getFixtureInfo() {
        return String.format("Fixture ID: %s, %s vs %s, Date: %s, Time: %s, Venue: %s, Status: %s",
                           id, homeTeam.getTeamName(), awayTeam.getTeamName(), date, time, venue, status);
    }
}
