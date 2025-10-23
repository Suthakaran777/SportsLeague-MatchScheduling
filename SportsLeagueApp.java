package java158;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

public class SportsLeagueApp {
    private static LeagueManager leagueManager = new LeagueManager();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("=== INDIAN SPORTS LEAGUE MANAGEMENT SYSTEM ===");
        
        initializeIndianSampleData();
        
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1 -> addTeam();
                case 2 -> addPlayer();
                case 3 -> createFixture();
                case 4 -> recordMatch();
                case 5 -> updateResult();
                case 6 -> viewStandings();
                case 7 -> viewDisciplinaryLog();
                case 8 -> viewTeamDisciplinaryRecords();
                case 9 -> running = false;
                default -> System.out.println("Invalid choice! Please try again.");
            }
        }
        
        System.out.println("Thank you for using Indian Sports League Management System!");
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Add Team");
        System.out.println("2. Add Player");
        System.out.println("3. Create Fixture");
        System.out.println("4. Record Match");
        System.out.println("5. Update Result");
        System.out.println("6. View Standings");
        System.out.println("7. View Disciplinary Log");
        System.out.println("8. View Team Disciplinary Records");
        System.out.println("9. Exit");
    }
    
    private static void addTeam() {
        System.out.println("\n--- Add New Team ---");
        String teamId = getStringInput("Enter Team ID: ");
        String teamName = getStringInput("Enter Team Name: ");
        
        try {
            leagueManager.addTeam(new Team(teamId, teamName));
            System.out.println("Team added successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private static void addPlayer() {
        System.out.println("\n--- Add New Player ---");
        leagueManager.viewAllTeams();
        
        String playerId = getStringInput("Enter Player ID: ");
        String name = getStringInput("Enter Player Name: ");
        String position = getStringInput("Enter Position: ");
        String teamId = getStringInput("Enter Team ID: ");
        
        Team team = leagueManager.getTeams().stream()
                .filter(t -> t.getId().equals(teamId))
                .findFirst()
                .orElse(null);
        
        if (team == null) {
            System.out.println("Team not found!");
            return;
        }
        
        try {
            leagueManager.addPlayer(new Player(playerId, name, position), team);
            System.out.println("Player added successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private static void createFixture() {
        System.out.println("\n--- Create New Fixture ---");
        leagueManager.viewAllTeams();
        
        String fixtureId = getStringInput("Enter Fixture ID: ");
        String dateStr = getStringInput("Enter Date (YYYY-MM-DD): ");
        String timeStr = getStringInput("Enter Time (HH:MM): ");
        String venue = getStringInput("Enter Venue: ");
        String homeTeamId = getStringInput("Enter Home Team ID: ");
        String awayTeamId = getStringInput("Enter Away Team ID: ");
        
        Team homeTeam = leagueManager.getTeams().stream()
                .filter(t -> t.getId().equals(homeTeamId))
                .findFirst()
                .orElse(null);
        
        Team awayTeam = leagueManager.getTeams().stream()
                .filter(t -> t.getId().equals(awayTeamId))
                .findFirst()
                .orElse(null);
        
        if (homeTeam == null || awayTeam == null) {
            System.out.println("One or both teams not found!");
            return;
        }
        
        if (homeTeam.equals(awayTeam)) {
            System.out.println("Home and away teams cannot be the same!");
            return;
        }
        
        try {
            LocalDate date = LocalDate.parse(dateStr);
            LocalTime time = LocalTime.parse(timeStr);
            Fixture fixture = new Fixture(fixtureId, date, time, venue, homeTeam, awayTeam);
            leagueManager.scheduleFixture(fixture);
            System.out.println("Fixture created successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private static void recordMatch() {
        System.out.println("\n--- Record Match ---");
        leagueManager.viewFixtures();
        
        String matchId = getStringInput("Enter Match ID to record: ");
        System.out.println("Match recording feature would be implemented here...");
    }
    
    private static void updateResult() {
        System.out.println("\n--- Update Match Result ---");
        leagueManager.viewMatches();
        
        String matchId = getStringInput("Enter Match ID to update result: ");
        System.out.println("Result update feature would be implemented here...");
    }
    
    private static void viewStandings() {
        leagueManager.viewStandings();
    }
    
    private static void viewDisciplinaryLog() {
        leagueManager.viewDisciplinaryLog();
    }
    
    private static void viewTeamDisciplinaryRecords() {
        leagueManager.viewAllTeams();
        String teamId = getStringInput("Enter Team ID to view disciplinary records: ");
        leagueManager.viewTeamDisciplinaryRecords(teamId);
    }
    
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }
    
    private static void initializeIndianSampleData() {
        Team team1 = new Team("T1", "Mumbai Indians");
        Team team2 = new Team("T2", "Chennai Super Kings");
        Team team3 = new Team("T3", "Royal Challengers Bangalore");
        Team team4 = new Team("T4", "Kolkata Knight Riders");
        
        leagueManager.addTeam(team1);
        leagueManager.addTeam(team2);
        leagueManager.addTeam(team3);
        leagueManager.addTeam(team4);
        
        leagueManager.addPlayer(new Player("P1", "Rohit Sharma", "Batsman"), team1);
        leagueManager.addPlayer(new Player("P2", "Jasprit Bumrah", "Bowler"), team1);
        leagueManager.addPlayer(new Player("P3", "Suryakumar Yadav", "Batsman"), team1);
        leagueManager.addPlayer(new Player("P4", "Hardik Pandya", "All-rounder"), team1);
        
        leagueManager.addPlayer(new Player("P5", "MS Dhoni", "Wicket-keeper"), team2);
        leagueManager.addPlayer(new Player("P6", "Ravindra Jadeja", "All-rounder"), team2);
        leagueManager.addPlayer(new Player("P7", "Ruturaj Gaikwad", "Batsman"), team2);
        leagueManager.addPlayer(new Player("P8", "Deepak Chahar", "Bowler"), team2);
        
        leagueManager.addPlayer(new Player("P9", "Virat Kohli", "Batsman"), team3);
        leagueManager.addPlayer(new Player("P10", "Mohammed Siraj", "Bowler"), team3);
        leagueManager.addPlayer(new Player("P11", "Dinesh Karthik", "Wicket-keeper"), team3);
        leagueManager.addPlayer(new Player("P12", "Glenn Maxwell", "All-rounder"), team3);
        
        leagueManager.addPlayer(new Player("P13", "Shreyas Iyer", "Batsman"), team4);
        leagueManager.addPlayer(new Player("P14", "Andre Russell", "All-rounder"), team4);
        leagueManager.addPlayer(new Player("P15", "Sunil Narine", "All-rounder"), team4);
        leagueManager.addPlayer(new Player("P16", "Varun Chakravarthy", "Bowler"), team4);
        
        try {
            Fixture fixture1 = new Fixture("F1", LocalDate.now().plusDays(1), 
                                         LocalTime.of(19, 30), "Wankhede Stadium, Mumbai", team1, team2);
            Fixture fixture2 = new Fixture("F2", LocalDate.now().plusDays(2), 
                                         LocalTime.of(15, 30), "M. Chinnaswamy Stadium, Bangalore", team3, team4);
            Fixture fixture3 = new Fixture("F3", LocalDate.now().plusDays(3), 
                                         LocalTime.of(19, 30), "Eden Gardens, Kolkata", team4, team1);
            Fixture fixture4 = new Fixture("F4", LocalDate.now().plusDays(4), 
                                         LocalTime.of(19, 30), "MA Chidambaram Stadium, Chennai", team2, team3);
            
            leagueManager.scheduleFixture(fixture1);
            leagueManager.scheduleFixture(fixture2);
            leagueManager.scheduleFixture(fixture3);
            leagueManager.scheduleFixture(fixture4);
            
            Player player1 = leagueManager.getPlayers().get(0);
            Player player5 = leagueManager.getPlayers().get(4);
            Match match1 = leagueManager.getMatches().get(0);
            
            leagueManager.addDisciplinaryRecord(
                new DisciplinaryRecord("DR1", player1, match1, "YELLOW", "Slow over rate")
            );
            leagueManager.addDisciplinaryRecord(
                new DisciplinaryRecord("DR2", player5, match1, "RED", "Physical altercation")
            );
            
        } catch (Exception e) {
            System.out.println("Error initializing sample fixtures: " + e.getMessage());
        }
        
        System.out.println("Indian Premier League data initialized successfully!");
        System.out.println("Teams: Mumbai Indians, Chennai Super Kings, Royal Challengers Bangalore, Kolkata Knight Riders");
        System.out.println("Players: Rohit Sharma, MS Dhoni, Virat Kohli, and other Indian cricket stars!");
    }
}