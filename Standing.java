package java158;

import java.util.Objects;

public class Standing extends Entity implements Comparable<Standing> {
    private Team team;
    private int played;
    private int wins;
    private int draws;
    private int losses;
    private int goalsFor;
    private int goalsAgainst;
    private int points;
    private int rank;
    
    public Standing(String standingId, Team team) {
        super(standingId);
        this.team = team;
        this.played = 0;
        this.wins = 0;
        this.draws = 0;
        this.losses = 0;
        this.goalsFor = 0;
        this.goalsAgainst = 0;
        this.points = 0;
        this.rank = 0;
    }
    
    public Team getTeam() { return team; }
    public int getPlayed() { return played; }
    public int getWins() { return wins; }
    public int getDraws() { return draws; }
    public int getLosses() { return losses; }
    public int getGoalsFor() { return goalsFor; }
    public int getGoalsAgainst() { return goalsAgainst; }
    public int getPoints() { return points; }
    public int getRank() { return rank; }
    public int getGoalDifference() { return goalsFor - goalsAgainst; }
    
    public void setRank(int rank) { this.rank = rank; }
    
    public void updateStanding(Result result) {
        Match match = result.getMatch();
        Team homeTeam = match.getFixture().getHomeTeam();
        Team awayTeam = match.getFixture().getAwayTeam();
        
        if (!team.equals(homeTeam) && !team.equals(awayTeam)) {
            return;
        }
        
        boolean isHomeTeam = team.equals(homeTeam);
        int teamGoals = isHomeTeam ? result.getHomeScore() : result.getAwayScore();
        int opponentGoals = isHomeTeam ? result.getAwayScore() : result.getHomeScore();
        
        played++;
        goalsFor += teamGoals;
        goalsAgainst += opponentGoals;
        
        if (teamGoals > opponentGoals) {
            wins++;
            points += 3;
        } else if (teamGoals == opponentGoals) {
            draws++;
            points += 1;
        } else {
            losses++;
        }
    }
    
    @Override
    public int compareTo(Standing other) {
        if (this.points != other.points) {
            return Integer.compare(other.points, this.points);
        }
        if (this.getGoalDifference() != other.getGoalDifference()) {
            return Integer.compare(other.getGoalDifference(), this.getGoalDifference());
        }
        return Integer.compare(other.goalsFor, this.goalsFor);
    }
    
    public String getStandingInfo() {
        return String.format("Rank: %d | %s | P: %d | W: %d | D: %d | L: %d | GF: %d | GA: %d | GD: %d | Pts: %d",
                           rank, team.getTeamName(), played, wins, draws, losses, 
                           goalsFor, goalsAgainst, getGoalDifference(), points);
    }
}
