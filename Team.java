package java158;

import java.util.ArrayList;
import java.util.List;

public class Team extends Entity {
    private String teamName;
    private List<Player> players;
    
    public Team(String teamId, String teamName) {
        super(teamId);
        this.teamName = teamName;
        this.players = new ArrayList<>();
    }
    
    public String getTeamName() { return teamName; }
    public List<Player> getPlayers() { return new ArrayList<>(players); }
    
    public void addPlayer(Player player) {
        if (!players.contains(player)) {
            players.add(player);
        }
    }
    
    public void removePlayer(Player player) {
        players.remove(player);
    }
    
    public String getTeamInfo() {
        return String.format("Team ID: %s, Name: %s, Players: %d", id, teamName, players.size());
    }
}
