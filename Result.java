package java158;

import java.util.HashMap;
import java.util.Map;

public class Result extends Entity {
    private Match match;
    private int homeScore;
    private int awayScore;
    private Map<Player, Integer> scorers;
    
    public Result(String resultId, Match match) {
        super(resultId);
        this.match = match;
        this.scorers = new HashMap<>(match.getScorers());
        calculateScores();
    }
    
    private void calculateScores() {
        this.homeScore = match.getHomeScore();
        this.awayScore = match.getAwayScore();
    }
    
    public Match getMatch() { return match; }
    public int getHomeScore() { return homeScore; }
    public int getAwayScore() { return awayScore; }
    public Map<Player, Integer> getScorers() { return new HashMap<>(scorers); }
    
    public Team getWinner() {
        if (homeScore > awayScore) {
            return match.getFixture().getHomeTeam();
        } else if (awayScore > homeScore) {
            return match.getFixture().getAwayTeam();
        }
        return null;
    }
    
    public String getResultInfo() {
        Team winner = getWinner();
        String result = (winner == null) ? "Draw" : "Winner: " + winner.getTeamName();
        return String.format("Result ID: %s, %s %d - %d %s, %s",
                           id, match.getFixture().getHomeTeam().getTeamName(), homeScore,
                           awayScore, match.getFixture().getAwayTeam().getTeamName(), result);
    }
}
