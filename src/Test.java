import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import static org.junit.jupiter.api.Assertions.*;

class DataTest {
    @BeforeEach
    void Beforeeach(){
        Data.reset();
    }
//    playerage, playerpoints, player3pointers, playerfreethrows, playerballpossesion

    static final String teamname1 = "Tigerclaws";
    static final int teamties1 = 3;
    static final int teamwins1 = 3;
    static final int teamlosses1 = 3;

    static final String teamname2 = "Wolves";
    static final int teamties2 = 3;
    static final int teamwins2 = 3;
    static final int teamlosses2 = 3;

    static final String teamname3 = null;
    static final int teamties3 = 0;
    static final int teamwins3 = 0;
    static final int teamlosses3 = 0;

    static final String player1_name = "John";
    static final int player1_age = 30;
    static final int player1_2pointers = 12;
    static final int player1_3pointers = 5;
    static final int player1_freethrow = 6;
    static final int player1_ballposession = 30;

    static final String player2_name = "Bob";
    static final int player2_age = 26;
    static final int player2_2pointers = 10;
    static final int player2_3pointers = 7;
    static final int player2_freethrows = 5;
    static final int player2_ballposession = 23;




    @org.junit.jupiter.api.Test
    void storeteamdata() {
        assertEquals(0, Data.teams.size());
        boolean success = Data.storeteamdata(teamname1, teamties1, teamwins1, teamlosses1);
        assertTrue(success);
        assertEquals(1, Data.teams.size());
        int [] stats = Data.teams.get(teamname1);
        assertEquals(teamties1, stats[0]);
        assertEquals(teamwins1, stats[1]);
        assertEquals(teamlosses1, stats[2]);
    }
    @org.junit.jupiter.api.Test
    void store2teamdata() {
        assertEquals(0, Data.teams.size());
        boolean success = Data.storeteamdata(teamname1, teamties1, teamwins1, teamlosses1);
        assertTrue(success);
        assertEquals(1, Data.teams.size());
        int [] stats = Data.teams.get(teamname1);
        assertEquals(teamties1, stats[0]);
        assertEquals(teamwins1, stats[1]);
        assertEquals(teamlosses1, stats[2]);
        success = Data.storeteamdata(teamname2, teamties2, teamwins2, teamlosses2);
        assertTrue(success);
        assertEquals(2, Data.teams.size());
        int [] stats2 = Data.teams.get(teamname2);
        assertEquals(teamties2, stats2[0]);
        assertEquals(teamwins2, stats2[1]);
        assertEquals(teamlosses2, stats2[2]);
    }
    @org.junit.jupiter.api.Test
    void store2teamdatsameteam() {
        assertEquals(0, Data.teams.size());
        boolean success = Data.storeteamdata(teamname1, teamties1, teamwins1, teamlosses1);
        assertTrue(success);
        assertEquals(1, Data.teams.size());
        int [] stats = Data.teams.get(teamname1);
        assertEquals(teamties1, stats[0]);
        assertEquals(teamwins1, stats[1]);
        assertEquals(teamlosses1, stats[2]);
        success = Data.storeteamdata(teamname1, teamties2, teamwins2, teamlosses2);
        assertFalse(success);
        assertEquals(1, Data.teams.size());
        int [] stats2 = Data.teams.get(teamname1);
        assertEquals(teamties2, stats2[0]);
        assertEquals(teamwins2, stats2[1]);
        assertEquals(teamlosses2, stats2[2]);
    }

    @org.junit.jupiter.api.Test
    void doesTeamNameExist() {
        Data.storeteamdata(teamname1, teamties1,teamwins1,teamlosses1);
        assertTrue(Data.DoesTeamNameExist(teamname1));
        assertFalse(Data.DoesTeamNameExist(teamname2));
    }
    @org.junit.jupiter.api.Test
    void doesTeamNameExist1() {
        assertFalse(Data.DoesTeamNameExist(teamname1));
        Data.storeteamdata(teamname1, teamties1,teamwins1,teamlosses1);
        assertTrue(Data.DoesTeamNameExist(teamname1));
    }
    @org.junit.jupiter.api.Test
    void does2TeamNameExist() {
        Data.storeteamdata(teamname1, teamties1,teamwins1,teamlosses1);
        Data.storeteamdata(teamname2, teamties2,teamwins2,teamlosses2);
        assertTrue(Data.DoesTeamNameExist(teamname1));
        assertTrue(Data.DoesTeamNameExist(teamname2));
    }

    @org.junit.jupiter.api.Test
    void storeplayerinteam() {
        assertEquals(0, Data.teamplayers.size());
        boolean success = Data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers,player1_freethrow, player1_ballposession);
        assertTrue(success);
        assertEquals(1, Data.teamplayers.size());
        HashMap<String, int[]> players = Data.teamplayers.get(teamname1);
        assertEquals(teamname1, players);
    }
    @org.junit.jupiter.api.Test
    void StoreNewPlayerInTeam1() {
        assertEquals(0, Data.teamplayers.size());
        boolean success = Data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers,player1_freethrow, player1_ballposession);
        assertTrue(success);
        assertEquals(1, Data.teamplayers.size());
        HashMap<String, int[]> players = Data.teamplayers.get(teamname1);
        int [] stats = players.get(player1_name);
        assertEquals(teamname1, players);
        assertEquals(player1_age, stats[0]);
        assertEquals(player1_2pointers, stats[1]);
        assertEquals(player1_3pointers, stats[2]);
        assertEquals(player1_freethrow, stats[3]);
        assertEquals(player1_ballposession, stats[4]);
    }

    @org.junit.jupiter.api.Test
    void StoreAlreadyExistingPlayerInTeam1() {
        assertEquals(0,Data.teamplayers.size());
        boolean success = Data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers,player1_freethrow, player1_ballposession);
        assertEquals(1,Data.teamplayers.size());
        assertEquals(1,Data.teamplayers.get(teamname1).size());
        assertTrue(success);
        boolean failed = Data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers,player1_freethrow, player1_ballposession);
        assertEquals(1,Data.teamplayers.size());
        assertEquals(1,Data.teamplayers.get(teamname1).size());
        assertFalse(failed);
    }

    @org.junit.jupiter.api.Test
    void RemovePlayerFromTeam1() {
        assertEquals(0,Data.teamplayers.size());
        boolean success = Data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers,player1_freethrow, player1_ballposession);
        assertEquals(1,Data.teamplayers.size());
        assertEquals(1,Data.teamplayers.get(teamname1).size());
        assertTrue(success);
        boolean success2 = Data.removeplayer(teamname1, player1_name);
        assertEquals(1,Data.teamplayers.size());
        assertEquals(0,Data.teamplayers.get(teamname1).size());
        assertTrue(success2);
    }

    @org.junit.jupiter.api.Test
    void RemoveNonExistentPlayerFromTeam1() {
        assertEquals(0,Data.teamplayers.size());
        boolean success = Data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers,player1_freethrow, player1_ballposession);
        assertEquals(1,Data.teamplayers.size());
        assertEquals(1,Data.teamplayers.get(teamname1).size());
        assertTrue(success);
        boolean failed = Data.removeplayer(teamname1, player2_name);
        assertEquals(1,Data.teamplayers.size());
        assertEquals(1,Data.teamplayers.get(teamname1).size());
        assertFalse(failed);
    }

    @org.junit.jupiter.api.Test
    void DoesPlayerExist () {
        assertEquals(0,Data.teamplayers.size());
        boolean success = Data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers,player1_freethrow, player1_ballposession);
        assertEquals(1,Data.teamplayers.size());
        boolean success2 = Data.DoesPlayerExist(player1_name);
        boolean failed = Data.DoesPlayerExist(player2_name);
        assertTrue(success2);
        assertFalse(failed);
    }

    @org.junit.jupiter.api.Test
    void Getteamlist () {
        assertEquals(0, Data.teams.size());
        boolean success = Data.storeteamdata(teamname3, teamties3, teamwins3, teamlosses3);
        assertFalse(Data.getteamlist());
    }
    @org.junit.jupiter.api.Test
    void Getteamlis1 () {
        assertEquals(0, Data.teams.size());
        boolean success = Data.storeteamdata(teamname1, teamties1, teamwins1, teamlosses1);
        assertTrue(Data.getteamlist());
    }
}

