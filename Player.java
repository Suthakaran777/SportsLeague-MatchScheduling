package java158;

public class Player extends Entity {
    private String name;
    private Team team;
    private String position;
    private int goalsScored;
    
    public Player(String playerId, String name, String position) {
        super(playerId);
        this.name = name;
        this.position = position;
        this.goalsScored = 0;
    }
    
    public String getName() { return name; }
    public Team getTeam() { return team; }
    public String getPosition() { return position; }
    public int getGoalsScored() { return goalsScored; }
    
    public void setTeam(Team team) { this.team = team; }
    public void addGoal() { goalsScored++; }
    
    public String getPlayerInfo() {
        String teamName = (team != null) ? team.getTeamName() : "No Team";
        return String.format("Player ID: %s, Name: %s, Position: %s, Team: %s, Goals: %d", 
                           id, name, position, teamName, goalsScored);
    }
}
