package java158;

public class DisciplinaryRecord extends Entity {
    private Player player;
    private Match match;
    private String cardType;
    private String reason;
    private int severity;
    
    public DisciplinaryRecord(String recordId, Player player, Match match, String cardType, String reason) {
        super(recordId);
        this.player = player;
        this.match = match;
        this.cardType = cardType.toUpperCase();
        this.reason = reason;
        this.severity = cardType.equalsIgnoreCase("RED") ? 2 : 1;
        
        if (!isPlayerInMatch(player)) {
            throw new IllegalArgumentException("Player not in this match");
        }
    }
    
    private boolean isPlayerInMatch(Player player) {
        Team playerTeam = player.getTeam();
        return playerTeam != null && 
               (playerTeam.equals(match.getFixture().getHomeTeam()) || 
                playerTeam.equals(match.getFixture().getAwayTeam()));
    }
    
    public Player getPlayer() { return player; }
    public Match getMatch() { return match; }
    public String getCardType() { return cardType; }
    public String getReason() { return reason; }
    public int getSeverity() { return severity; }
    
    public String getRecordInfo() {
        return String.format("Record ID: %s | Player: %s | Match: %s vs %s | Card: %s | Reason: %s",
                           id, player.getName(), 
                           match.getFixture().getHomeTeam().getTeamName(),
                           match.getFixture().getAwayTeam().getTeamName(),
                           cardType, reason);
    }
}
