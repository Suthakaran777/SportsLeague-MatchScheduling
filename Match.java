package java158;

import java.util.HashMap;
import java.util.Map;

public class Match extends Entity {
    private Fixture fixture;
    private String status;
    private Team winner;
    private Map<Player, Integer> scorers;
    
    public Match(String matchId, Fixture fixture) {
        super(matchId);
        this.fixture = fixture;
        this.status = "NOT_STARTED";
        this.scorers = new HashMap<>();
        this.fixture.setStatus("SCHEDULED");
    }
    
    public Fixture getFixture() { return fixture; }
    public String getStatus() { return status; }
    public Team getWinner() { return winner; }
    public Map<Player, Integer> getScorers() { return new HashMap<>(scorers); }
    
    public void startMatch() {
        status = "LIVE";
        fixture.setStatus("LIVE");
    }
    
    public void endMatch(Team winner) {
        status = "COMPLETED";
        fixture.setStatus("COMPLETED");
        this.winner = winner;
    }
    
    public void addGoal(Player player) {
        if (!isPlayerInMatch(player)) {
            throw new IllegalArgumentException("Player not in this match");
        }
        scorers.put(player, scorers.getOrDefault(player, 0) + 1);
        player.addGoal();
    }
    
    private boolean isPlayerInMatch(Player player) {
        Team playerTeam = player.getTeam();
        return playerTeam != null && 
               (playerTeam.equals(fixture.getHomeTeam()) || playerTeam.equals(fixture.getAwayTeam()));
    }
    
    public int getHomeScore() {
        return scorers.entrySet().stream()
                .filter(entry -> entry.getKey().getTeam().equals(fixture.getHomeTeam()))
                .mapToInt(Map.Entry::getValue)
                .sum();
    }
    
    public int getAwayScore() {
        return scorers.entrySet().stream()
                .filter(entry -> entry.getKey().getTeam().equals(fixture.getAwayTeam()))
                .mapToInt(Map.Entry::getValue)
                .sum();
    }
    
    public String getMatchInfo() {
        return String.format("Match ID: %s, %s %d - %d %s, Status: %s",
                           id, fixture.getHomeTeam().getTeamName(), getHomeScore(),
                           getAwayScore(), fixture.getAwayTeam().getTeamName(), status);
    }
}
