import org.junit.jupiter.api.BeforeEach;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;



class DataTest {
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

    private static Data data;

    @BeforeEach
    void BeforeEach() {
        data = new Data();
    }


    @org.junit.jupiter.api.Test
    void reset() {
        data.storeteamdata(teamname1, teamties1, teamwins1, teamlosses1);
        assertEquals(1, data.getallteams().size());
        data.reset();
        assertEquals(0, data.getallteams().size());
    }

    @org.junit.jupiter.api.Test
    void reset1() {
        data.storeteamdata(teamname1, teamties1, teamwins1, teamlosses1);
        assertEquals(1, data.getallteams().size());
        data.reset();
        assertNotEquals(1, data.getallteams().size());
    }

    @org.junit.jupiter.api.Test
    void storeteamdata() {
        assertEquals(0, data.getallteams().size());
        boolean success = data.storeteamdata(teamname1, teamties1, teamwins1, teamlosses1);
        assertTrue(success);
        assertEquals(1, data.getallteams().size());
        Team stats = data.teams.get(teamname1);
        assertEquals(teamties1, stats.getTeamTies());
        assertEquals(teamwins1, stats.getTeamWins());
        assertEquals(teamlosses1, stats.getTeamLosses());
    }

    @org.junit.jupiter.api.Test
    void store2teamdata() {
        assertEquals(0, data.getallteams().size());
        boolean success = data.storeteamdata(teamname1, teamties1, teamwins1, teamlosses1);
        assertTrue(success);
        assertEquals(1, data.getallteams().size());
        Team stats = data.teams.get(teamname1);
        assertEquals(teamties1, stats.getTeamTies());
        assertEquals(teamwins1, stats.getTeamWins());
        assertEquals(teamlosses1, stats.getTeamLosses());
        success = data.storeteamdata(teamname2, teamties2, teamwins2, teamlosses2);
        assertTrue(success);
        assertEquals(2, data.getallteams().size());
        Team stats2 = data.teams.get(teamname2);
        assertEquals(teamties2, stats2.getTeamTies());
        assertEquals(teamwins2, stats2.getTeamWins());
        assertEquals(teamlosses2, stats2.getTeamLosses());
    }

    @org.junit.jupiter.api.Test
    void store2teamdatsameteam() {
        assertEquals(0, data.getallteams().size());
        boolean success = data.storeteamdata(teamname1, teamties1, teamwins1, teamlosses1);
        assertTrue(success);
        assertEquals(1, data.getallteams().size());
        Team stats = data.teams.get(teamname1);
        assertEquals(teamties1, stats.getTeamTies());
        assertEquals(teamwins1, stats.getTeamWins());
        assertEquals(teamlosses1, stats.getTeamLosses());
        success = data.storeteamdata(teamname1, teamties2, teamwins2, teamlosses2);
        assertFalse(success);
        assertEquals(1, data.getallteams().size());
        Team stats2 = data.teams.get(teamname1);
        assertEquals(teamties2, stats2.getTeamTies());
        assertEquals(teamwins2, stats2.getTeamWins());
        assertEquals(teamlosses2, stats2.getTeamLosses());
    }

    @org.junit.jupiter.api.Test
    void doesTeamNameExist() {
        data.storeteamdata(teamname1, teamties1, teamwins1, teamlosses1);
        assertTrue(data.DoesTeamNameExist(teamname1));
        assertFalse(data.DoesTeamNameExist(teamname2));
    }

    @org.junit.jupiter.api.Test
    void doesTeamNameExist1() {
        assertFalse(data.DoesTeamNameExist(teamname1));
        data.storeteamdata(teamname1, teamties1, teamwins1, teamlosses1);
        assertTrue(data.DoesTeamNameExist(teamname1));
    }

    @org.junit.jupiter.api.Test
    void does2TeamNameExist() {
        data.storeteamdata(teamname1, teamties1, teamwins1, teamlosses1);
        data.storeteamdata(teamname2, teamties2, teamwins2, teamlosses2);
        assertTrue(data.DoesTeamNameExist(teamname1));
        assertTrue(data.DoesTeamNameExist(teamname2));
    }

    @org.junit.jupiter.api.Test
    void storeplayerinteam() {
        assertEquals(0, data.teamplayers.size());
        data.storeteamdata(teamname1, teamties1,teamwins1,teamlosses1);
        boolean success = data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers, player1_freethrow);
        assertTrue(success);
        assertEquals(1, data.teamplayers.size());
        HashMap<String, Player> players = data.teamplayers.get(teamname1);
        assertEquals(data.teamplayers.get(teamname1), players);
    }

    @org.junit.jupiter.api.Test
    void StoreNewPlayerInTeam1() {
        assertEquals(0, data.teamplayers.size());
        data.storeteamdata(teamname1, teamties1,teamwins1,teamlosses1);
        boolean success = data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers, player1_freethrow);
        assertTrue(success);
        assertEquals(1, data.teamplayers.size());
        HashMap<String, Player> players = data.teamplayers.get(teamname1);
        Player stats = players.get(player1_name);
        assertEquals(data.teamplayers.get(teamname1), players);
        assertEquals(player1_age, stats.getPlayerAge());
        assertEquals(player1_2pointers, stats.getPlayerTwoPointers());
        assertEquals(player1_3pointers, stats.getPlayerThreePointers());
        assertEquals(player1_freethrow, stats.getPlayerFreeThrows());
    }

    @org.junit.jupiter.api.Test
    void StoreAlreadyExistingPlayerInTeam1() {
        assertEquals(0, data.teamplayers.size());
        data.storeteamdata(teamname1, teamties1,teamwins1,teamlosses1);
        boolean success = data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers, player1_freethrow);
        assertEquals(1, data.teamplayers.size());
        assertEquals(1, data.teamplayers.get(teamname1).size());
        assertTrue(success);
        boolean failed = data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers, player1_freethrow);
        assertEquals(1, data.teamplayers.size());
        assertEquals(1, data.teamplayers.get(teamname1).size());
        assertFalse(failed);
    }

    @org.junit.jupiter.api.Test
    void RemovePlayerFromTeam1() {
        assertEquals(0, data.teamplayers.size());
        data.storeteamdata(teamname1, teamties1,teamwins1,teamlosses1);
        boolean success = data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers, player1_freethrow);
        assertEquals(1, data.teamplayers.size());
        assertEquals(1, data.teamplayers.get(teamname1).size());
        assertTrue(success);
        boolean success2 = data.removeplayer(teamname1, player1_name);
        assertEquals(1, data.teamplayers.size());
        assertEquals(0, data.teamplayers.get(teamname1).size());
        assertTrue(success2);
    }

    @org.junit.jupiter.api.Test
    void RemoveNonExistentPlayerFromTeam1() {
        assertEquals(0, data.teamplayers.size());
        data.storeteamdata(teamname1, teamties1,teamwins1,teamlosses1);
        boolean success = data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers, player1_freethrow);
        assertEquals(1, data.teamplayers.size());
        assertEquals(1, data.teamplayers.get(teamname1).size());
        assertTrue(success);
        boolean failed = data.removeplayer(teamname1, player2_name);
        assertEquals(1, data.teamplayers.size());
        assertEquals(1, data.teamplayers.get(teamname1).size());
        assertFalse(failed);
    }

    @org.junit.jupiter.api.Test
    void Removeplayer2() {
        assertEquals(0, data.teamplayers.size());
        data.storeteamdata(teamname1, teamties1,teamwins1,teamlosses1);
        boolean success = data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers, player1_freethrow);
        assertEquals(1, data.teamplayers.size());
        assertEquals(1, data.teamplayers.get(teamname1).size());
        assertTrue(success);
        boolean success1 = data.storeplayerinteam(teamname1, player2_name, player1_age, player1_2pointers, player1_3pointers, player1_freethrow);
        assertTrue(success1);
        boolean worked = data.removeplayer(teamname1, player1_name);
        assertEquals(1, data.teamplayers.size());
        assertEquals(1, data.teamplayers.get(teamname1).size());
        assertTrue(worked);
        boolean removed = data.removeplayer(teamname1, player2_name);
        assertEquals(1, data.teamplayers.size());
        assertEquals(0, data.teamplayers.get(teamname1).size());
        assertTrue(removed);

    }

    @org.junit.jupiter.api.Test
    void DoesPlayerExist() {
        assertEquals(0, data.teamplayers.size());
        data.storeteamdata(teamname1, teamties1,teamwins1,teamlosses1);
        boolean success = data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers, player1_freethrow);
        assertEquals(1, data.teamplayers.size());
        boolean success2 = data.DoesPlayerExist(player1_name);
        boolean failed = data.DoesPlayerExist(player2_name);
        assertTrue(success2);
        assertFalse(failed);
    }

    @org.junit.jupiter.api.Test
    void Doesteamnameexist() {
        assertEquals(0, data.getallteams().size());
        data.storeteamdata(teamname1, teamties1, teamwins1, teamlosses1);
        assertTrue(data.DoesTeamNameExist(teamname1));
    }

    @org.junit.jupiter.api.Test
    void Doesteamnameexist1() {
        assertEquals(0, data.getallteams().size());
        data.storeteamdata(teamname1, teamties1, teamwins1, teamlosses1);
        assertFalse(data.DoesTeamNameExist(teamname2));
    }

    @org.junit.jupiter.api.Test
    void MostsScoringPlayer() {
        assertEquals(0,data.teamplayers.size());
        boolean success = data.storeplayerinteam("The Birinders", "Ajminder", 25, 2, 3, 4);
        assertTrue(success);
        assertEquals(1, data.teamplayers.size());
        boolean success2 = data.storeplayerinteam("The Suns", "Rehan", 21, 4, 3, 5);
        assertTrue(success2);
        assertEquals(2, data.teamplayers.size());
        boolean success3 = data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers, player1_freethrow);
        assertTrue(success3);
        assertEquals(3, data.teamplayers.size());
        ArrayList<ArrayList<Object>> actual_ans = data.getmostscoringplayers();
        ArrayList<ArrayList<Object>> expected_ans = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1, "John", 45)),
                new ArrayList<>(Arrays.asList(2, "Rehan", 22)),
                new ArrayList<>(Arrays.asList(3, "Ajminder", 17))
        ));
        assertEquals(expected_ans, actual_ans);
    }

    /*@org.junit.jupiter.api.Test
    void MostsScoringPlayer2() {
        assertEquals(0, core.data.teamplayers.size());
        boolean success = data.storeplayerinteam("The Birinders", "Ajminder", 25, 2, 3, 4, 20);
        assertTrue(success);
        assertEquals(1, data.teamplayers.size());
        boolean success2 = data.storeplayerinteam("The Suns", "Rehan", 21, 4, 3, 5, 20);
        assertTrue(success2);
        assertEquals(2, data.teamplayers.size());
        boolean success3 = data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers, player1_freethrow);
        assertTrue(success3);
        assertEquals(3, data.teamplayers.size());
        List<Integer> actual_ans = data.mostscoringplayer(core.data.teamplayers);
        List<Integer> expected_ans = new ArrayList<>();
        expected_ans.add(17);
        expected_ans.add(45);
        expected_ans.add(22);
        assertNotEquals(expected_ans, actual_ans);
    }

    @org.junit.jupiter.api.Test
    void MostsScoringPlayer1() {
        assertEquals(0, core.data.teamplayers.size());
        boolean success = data.storeplayerinteam("The Birinders", "Ajminder", 25, 4, 3, 5, 20);
        assertTrue(success);
        assertEquals(1, data.teamplayers.size());
        boolean success2 = data.storeplayerinteam("The Suns", "Rehan", 21, 4, 3, 5, 20);
        assertTrue(success2);
        assertEquals(2, data.teamplayers.size());
        boolean success3 = data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers, player1_freethrow);
        assertTrue(success3);
        assertEquals(3, data.teamplayers.size());
        List<Integer> actual_ans = data.mostscoringplayer(core.data.teamplayers);
        List<Integer> expected_ans = new ArrayList<>();
        expected_ans.add(22);
        expected_ans.add(45);
        assertEquals(expected_ans, actual_ans);
    }

    //List<Integer> mostscoringteams(HashMap<String, HashMap<String, int[]>> teamplayers)
    @org.junit.jupiter.api.Test
    void MostsScoringTeams() {
        assertEquals(0, data.teamplayers.size());
        boolean success = data.storeplayerinteam("The Suns", "Ajminder", 25, 2, 3, 4, 20);//17
        assertTrue(success);
        boolean success2 = data.storeplayerinteam("The Suns", "Rehan", 21, 4, 3, 5, 20);//22
        assertTrue(success2);
        boolean success3 = data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers, player1_freethrow);//45
        assertTrue(success3);
        boolean success4 = data.storeplayerinteam(teamname1, player2_name, player2_age, player2_2pointers, player2_3pointers, player2_freethrows, player2_ballposession);//46
        assertTrue(success4);
        List<Integer> actual_ans = data.mostscoringteams(core.data.teamplayers);
        List<Integer> expected_ans = new ArrayList<>();
        expected_ans.add(39);
        expected_ans.add(91);
        assertEquals(expected_ans, actual_ans);
    }

    @org.junit.jupiter.api.Test
    void MostsScoringTeams1() {
        assertEquals(0, data.teamplayers.size());
        boolean success = data.storeplayerinteam("The Suns", "Ajminder", 25, 2, 6, 4, 20);//17
        assertTrue(success);
        boolean success2 = data.storeplayerinteam("The Suns", "Rehan", 21, 4, 3, 5, 20);//22
        assertTrue(success2);
        boolean success3 = data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers, player1_freethrow);//45
        assertTrue(success3);
        boolean success4 = data.storeplayerinteam(teamname1, player2_name, player2_age, player2_2pointers, player2_3pointers, player2_freethrows, player2_ballposession);//46
        assertTrue(success4);
        List<Integer> actual_ans = data.mostscoringteams(core.data.teamplayers);
        List<Integer> expected_ans = new ArrayList<>();
        expected_ans.add(48);
        expected_ans.add(91);
        assertEquals(expected_ans, actual_ans);
    }

    @org.junit.jupiter.api.Test
    void MostsScoringTeams2() {
        assertEquals(0, data.teamplayers.size());
        boolean success = data.storeplayerinteam("The Suns", "Ajminder", 25, 2, 6, 4, 20);//17
        assertTrue(success);
        boolean success2 = data.storeplayerinteam("The Suns", "Rehan", 21, 4, 3, 5, 20);//22
        assertTrue(success2);
        boolean success3 = data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers, player1_freethrow);//45
        assertTrue(success3);
        boolean success4 = data.storeplayerinteam(teamname1, player2_name, player2_age, player2_2pointers, player2_3pointers, player2_freethrows, player2_ballposession);//46
        assertTrue(success4);
        List<Integer> actual_ans = data.mostscoringteams(core.data.teamplayers);
        List<Integer> expected_ans = new ArrayList<>();
        expected_ans.add(91);
        expected_ans.add(48);
        assertNotEquals(expected_ans, actual_ans);
    }

    //List<Integer> playernearretirement(HashMap<String, HashMap<String, int[]>> teamplayers)
    @org.junit.jupiter.api.Test
    void PlayersNearRetirement() {
        assertEquals(0, data.teamplayers.size());
        boolean success = data.storeplayerinteam("The Suns", "Ajminder", 25, 2, 3, 4, 20);//17
        assertTrue(success);
        boolean success2 = data.storeplayerinteam("The Suns", "Rehan", 21, 4, 3, 5, 20);//22
        assertTrue(success2);
        boolean success3 = data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers, player1_freethrow);//45
        assertTrue(success3);
        boolean success4 = data.storeplayerinteam(teamname1, player2_name, player2_age, player2_2pointers, player2_3pointers, player2_freethrows, player2_ballposession);//46
        assertTrue(success4);
        List<Integer> actual_ans = data.playernearretirement(core.data.teamplayers);
        List<Integer> expected_ans = new ArrayList<>();
        expected_ans.add(21);
        expected_ans.add(25);
        expected_ans.add(26);
        expected_ans.add(30);
        assertEquals(expected_ans, actual_ans);
    }

    @org.junit.jupiter.api.Test
    void PlayersNearRetirement1() {
        assertEquals(0, data.teamplayers.size());
        boolean success = data.storeplayerinteam("The Suns", "Ajminder", 35, 2, 3, 4, 20);//17
        assertTrue(success);
        boolean success2 = data.storeplayerinteam("The Suns", "Rehan", 21, 4, 3, 5, 20);//22
        assertTrue(success2);
        boolean success3 = data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers, player1_freethrow);//45
        assertTrue(success3);
        boolean success4 = data.storeplayerinteam(teamname1, player2_name, player2_age, player2_2pointers, player2_3pointers, player2_freethrows, player2_ballposession);//46
        assertTrue(success4);
        List<Integer> actual_ans = data.playernearretirement(core.data.teamplayers);
        List<Integer> expected_ans = new ArrayList<>();
        expected_ans.add(21);
        expected_ans.add(26);
        expected_ans.add(30);
        expected_ans.add(35);
        assertEquals(expected_ans, actual_ans);
    }

    @org.junit.jupiter.api.Test
    void PlayersNearRetirement2() {
        assertEquals(0, data.teamplayers.size());
        boolean success = data.storeplayerinteam("The Suns", "Ajminder", 35, 2, 3, 4, 20);//17
        assertTrue(success);
        boolean success2 = data.storeplayerinteam("The Suns", "Rehan", 21, 4, 3, 5, 20);//22
        assertTrue(success2);
        boolean success3 = data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers, player1_freethrow);//45
        assertTrue(success3);
        boolean success4 = data.storeplayerinteam(teamname1, player2_name, player2_age, player2_2pointers, player2_3pointers, player2_freethrows, player2_ballposession);//46
        assertTrue(success4);
        List<Integer> actual_ans = data.playernearretirement(core.data.teamplayers);
        List<Integer> expected_ans = new ArrayList<>();
        expected_ans.add(21);
        expected_ans.add(35);
        expected_ans.add(30);
        expected_ans.add(26);
        assertNotEquals(expected_ans, actual_ans);
    }

    //List<Double> winratio(HashMap<String, int[]> team)
    //core.data.storeteamdata(String teamname, int teampoints, int teamwins, int teamlosses)
    @org.junit.jupiter.api.Test
    void winratio() {
        assertEquals(0, data.getallteams().size());
        boolean success = data.storeteamdata(teamname1, 2, 2, 2);
        assertEquals(1, data.getallteams().size());
        assertTrue(success);
        boolean success2 = data.storeteamdata(teamname2, 4, 2, 6);
        assertEquals(2, core.data.getallteams().size());
        assertTrue(success2);
        List<Double> actual_ans = data.winratio(core.data.teams);
        List<Double> expected_ans = new ArrayList<>();
        Double ratio1 = 2.0 / 12;
        Double ratio2 = 2.0 / 6;
        expected_ans.add(ratio1);
        expected_ans.add(ratio2);
        assertEquals(expected_ans, actual_ans);
    }

    @org.junit.jupiter.api.Test
    void winratio2() {
        assertEquals(0, data.getallteams().size());
        boolean success = data.storeteamdata(teamname1, 2, 4, 2);
        assertEquals(1, data.getallteams().size());
        assertTrue(success);
        boolean success2 = data.storeteamdata(teamname2, 4, 2, 6);
        assertEquals(2, core.data.getallteams().size());
        assertTrue(success2);
        List<Double> actual_ans = data.winratio(core.data.teams);
        List<Double> expected_ans = new ArrayList<>();
        Double ratio1 = 2.0 / 12;
        Double ratio2 = 4.0 / 8;
        expected_ans.add(ratio1);
        expected_ans.add(ratio2);
        assertEquals(expected_ans, actual_ans);
    }

    @org.junit.jupiter.api.Test
    void winratio1() {
        assertEquals(0, data.getallteams().size());
        boolean success = data.storeteamdata(teamname1, 2, 8, 2);
        assertEquals(1, data.getallteams().size());
        assertTrue(success);
        boolean success2 = data.storeteamdata(teamname2, 4, 2, 10);
        assertEquals(2, core.data.getallteams().size());
        assertTrue(success2);
        List<Double> actual_ans = data.winratio(core.data.teams);
        List<Double> expected_ans = new ArrayList<>();
        Double ratio1 = 2.0 / 14;
        Double ratio2 = 2.0 / 12;
        expected_ans.add(ratio2);
        expected_ans.add(ratio1);
        assertNotEquals(expected_ans, actual_ans);
    }*/
}
