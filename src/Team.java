import java.util.ArrayList;

/**
 * Name: Henis Patel, Jashan Bhinder, Rehan Ahmed
 * Date: March 21st, 2024
 * Tutorial: 04
 */

/**
 * team object class that extends the parent basketball class
 */
public class Team extends Basketball{
    protected int team_ties;//instance variables
    protected int team_wins;
    protected int team_losses;
    protected final ArrayList<Player> playerlist;

    public Team(String team_name, int team_ties, int team_wins, int team_losses) {//constructor
        super(team_name);
        this.team_ties = team_ties;
        this.team_wins = team_wins;
        this.team_losses = team_losses;
        this.playerlist = new ArrayList<>();
    }
    public int getTeamTies() {//getters
        return team_ties;
    }
    public int getTeamWins() {
        return team_wins;
    }
    public int getTeamLosses() {
        return team_losses;
    }

    public double calculateWinPercentage() {//methods
        int totalGames = team_ties + team_wins + team_losses;
        if (totalGames == 0) {
            return 0.0;
        }
        return (double) team_wins / totalGames;
    }

    public int calculateTotalPoints() {
        int totalPoints = 0;
        for (Player player : playerlist) {
            totalPoints += player.calculatePlayerPoints();
        }
        return totalPoints;
    }

    public void addPlayer(Player player) {
        playerlist.add(player);
    }

    @Override
    public int getComparableValue() {
        // Compare teams based on their win percentage
        return (int) (calculateWinPercentage() * 100);
    }
    @Override
    public String toString() {//overriding the tostring
        return name;
    }
}
