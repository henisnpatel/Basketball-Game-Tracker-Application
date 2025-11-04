/**
 * Name: Henis Patel, Jashan Bhinder, Rehan Ahmed
 * Date: April 11, 2024
 * Tutorial: 04
 */


/**
 * player class that extends the parent basketball class
 */
public class Player extends Basketball{

    protected final String team_name;//instance fields
    protected final int player_age;
    protected final int player_2_pointers;
    protected final int player_3_pointers;
    protected final int player_free_throws;

    //constructor
    public Player(String team_name, String player_name, int player_age, int player_two_pointers, int player_three_pointers, int player_free_throws) {//constructor
        super(player_name);
        this.team_name = team_name;
        this.player_age = player_age;
        this.player_2_pointers = player_two_pointers;
        this.player_3_pointers = player_three_pointers;
        this.player_free_throws = player_free_throws;

    }

    //getters and setters
    public String getPlayerTeamName(){//getters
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

    public int calculatePlayerPoints() {//methods
        return (2 * player_2_pointers) + (3 * player_3_pointers) + player_free_throws;
    }

    //comparable
    @Override
    public int getComparableValue() {
        //compare players based on their age
        return player_age;
    }
    //tostring
    @Override
    public String toString() {//override the tostring
        return name;
    }

}



