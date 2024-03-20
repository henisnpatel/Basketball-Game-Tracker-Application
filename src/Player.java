
/**
 * Name: Henis Patel, Jashan Bhinder, Rehan Ahmed
 * Date: March 21st, 2024
 * Tutorial: 04
 */

public class Player {

    private final String player_name;
    private final String team_name;
    private final int player_age;
    private final int player_2_pointers;
    private final int player_3_pointers;
    private final int player_free_throws;

    public Player(String player_name, String team_name, int player_age, int player_two_pointers, int player_three_pointers, int player_free_throws) {
        this.player_name = player_name;
        this.team_name = team_name;
        this.player_age = player_age;
        this.player_2_pointers = player_two_pointers;
        this.player_3_pointers = player_three_pointers;
        this.player_free_throws = player_free_throws;

    }
    public String getPlayerName(){
        return player_name;
    }
    public String getPlayerTeamName(){
        return team_name;
    }
    public int getPlayerAge(){
        return player_age;
    }
    public int getPlayerTwoPointers(){
        return player_2_pointers;
    }
    public int getPlayerThreePointers(){
        return player_3_pointers;
    }
    public int getPlayerFreeThrows(){
        return player_free_throws;
    }

    public int calculatePlayerPoints() {
        return (2 * player_2_pointers) + (3 * player_3_pointers) + player_free_throws;
    }


}



