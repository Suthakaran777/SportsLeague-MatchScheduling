package java158;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

public class LeagueManager {
    private List<Team> teams;
    private List<Player> players;
    private List<Fixture> fixtures;
    private List<Match> matches;
    private List<Result> results;
    private List<Standing> standings;
    private List<DisciplinaryRecord> disciplinaryRecords;
    
    public LeagueManager() {
        this.teams = new ArrayList<>();
        this.players = new ArrayList<>();
        this.fixtures = new ArrayList<>();
        this.matches = new ArrayList<>();
        this.results = new ArrayList<>();
        this.standings = new ArrayList<>();
        this.disciplinaryRecords = new ArrayList<>();
    }
    
    public void addTeam(Team team) {
        if (teams.stream().anyMatch(t -> t.getId().equals(team.getId()))) {
            throw new IllegalArgumentException("Team ID already exists");
        }
        teams.add(team);
        standings.add(new Standing("STAND_" + team.getId(), team));
    }
    
    public void addPlayer(Player player, Team team) {
        if (players.stream().anyMatch(p -> p.getId().equals(player.getId()))) {
            throw new IllegalArgumentException("Player ID already exists");
        }
        player.setTeam(team);
        team.addPlayer(player);
        players.add(player);
    }
    
    public void scheduleFixture(Fixture fixture) {
        boolean hasConflict = fixtures.stream()
                .filter(f -> f.getDate().equals(fixture.getDate()) && f.getTime().equals(fixture.getTime()))
                .anyMatch(f -> f.hasTeamConflict(fixture.getHomeTeam()) || f.hasTeamConflict(fixture.getAwayTeam()));
        
        if (hasConflict) {
            throw new IllegalArgumentException("Team clash detected at the same date/time");
        }
        
        fixtures.add(fixture);
        matches.add(new Match("MATCH_" + fixture.getId(), fixture));
    }
    
    public void recordMatchResult(String matchId, Map<Player, Integer> goals) {
        Match match = findMatchById(matchId);
        if (match == null) {
            throw new IllegalArgumentException("Match not found");
        }
        
        match.startMatch();
        
        for (Map.Entry<Player, Integer> entry : goals.entrySet()) {
            for (int i = 0; i < entry.getValue(); i++) {
                match.addGoal(entry.getKey());
            }
        }
        
        Team winner = null;
        if (match.getHomeScore() > match.getAwayScore()) {
            winner = match.getFixture().getHomeTeam();
        } else if (match.getAwayScore() > match.getHomeScore()) {
            winner = match.getFixture().getAwayTeam();
        }
        
        match.endMatch(winner);
        
        Result result = new Result("RESULT_" + matchId, match);
        results.add(result);
        updateStandings(result);
    }
    
    private void updateStandings(Result result) {
        for (Standing standing : standings) {
            standing.updateStanding(result);
        }
        
        Collections.sort(standings);
        for (int i = 0; i < standings.size(); i++) {
            standings.get(i).setRank(i + 1);
        }
    }
    
    public void addDisciplinaryRecord(DisciplinaryRecord record) {
        disciplinaryRecords.add(record);
    }
    
    private Match findMatchById(String matchId) {
        return matches.stream()
                .filter(m -> m.getId().equals(matchId))
                .findFirst()
                .orElse(null);
    }
    
    private Team findTeamById(String teamId) {
        return teams.stream()
                .filter(t -> t.getId().equals(teamId))
                .findFirst()
                .orElse(null);
    }
    
    private Player findPlayerById(String playerId) {
        return players.stream()
                .filter(p -> p.getId().equals(playerId))
                .findFirst()
                .orElse(null);
    }
    
    public List<Team> getTeams() { return new ArrayList<>(teams); }
    public List<Player> getPlayers() { return new ArrayList<>(players); }
    public List<Fixture> getFixtures() { return new ArrayList<>(fixtures); }
    public List<Match> getMatches() { return new ArrayList<>(matches); }
    public List<Standing> getStandings() { return new ArrayList<>(standings); }
    public List<DisciplinaryRecord> getDisciplinaryRecords() { return new ArrayList<>(disciplinaryRecords); }
    
    public void viewAllTeams() {
        System.out.println("\n=== ALL TEAMS ===");
        teams.forEach(team -> System.out.println(team.getTeamInfo()));
    }
    
    public void viewAllPlayers() {
        System.out.println("\n=== ALL PLAYERS ===");
        players.forEach(player -> System.out.println(player.getPlayerInfo()));
    }
    
    public void viewFixtures() {
        System.out.println("\n=== ALL FIXTURES ===");
        fixtures.forEach(fixture -> System.out.println(fixture.getFixtureInfo()));
    }
    
    public void viewMatches() {
        System.out.println("\n=== ALL MATCHES ===");
        matches.forEach(match -> System.out.println(match.getMatchInfo()));
    }
    
    public void viewStandings() {
        System.out.println("\n=== LEAGUE STANDINGS ===");
        System.out.println("Rank | Team | Played | Wins | Draws | Losses | GF | GA | GD | Points");
        System.out.println("-------------------------------------------------------------------");
        standings.forEach(standing -> System.out.println(standing.getStandingInfo()));
    }
    
    public void viewDisciplinaryLog() {
        System.out.println("\n=== DISCIPLINARY RECORDS ===");
        if (disciplinaryRecords.isEmpty()) {
            System.out.println("No disciplinary records found.");
        } else {
            disciplinaryRecords.forEach(record -> System.out.println(record.getRecordInfo()));
        }
    }
    
    public void viewTeamDisciplinaryRecords(String teamId) {
        Team team = findTeamById(teamId);
        if (team == null) {
            System.out.println("Team not found!");
            return;
        }
        
        System.out.println("\n=== DISCIPLINARY RECORDS FOR " + team.getTeamName().toUpperCase() + " ===");
        List<DisciplinaryRecord> teamRecords = disciplinaryRecords.stream()
                .filter(record -> record.getPlayer().getTeam().equals(team))
                .collect(Collectors.toList());
        
        if (teamRecords.isEmpty()) {
            System.out.println("No disciplinary records for this team.");
        } else {
            teamRecords.forEach(record -> System.out.println(record.getRecordInfo()));
        }
    }
}