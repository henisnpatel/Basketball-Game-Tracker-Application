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
    void ResetTest1() {
        data.storeteamdata(teamname1, teamties1, teamwins1, teamlosses1);
        assertEquals(1, data.getallteams().size());
        data.reset();
        assertEquals(0, data.getallteams().size());
    }

    @org.junit.jupiter.api.Test
    void ResetTest2() {
        data.storeteamdata(teamname1, teamties1, teamwins1, teamlosses1);
        assertEquals(1, data.getallteams().size());
        data.reset();
        assertNotEquals(1, data.getallteams().size());
    }

    @org.junit.jupiter.api.Test
    void StoreTeamDataTest1() {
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
    void StoreTeamDataTest2() {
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
    void StoreTeamDataTest3() {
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
    void DoesTeamNameExistTest1() {
        data.storeteamdata(teamname1, teamties1, teamwins1, teamlosses1);
        assertTrue(data.DoesTeamNameExist(teamname1));
        assertFalse(data.DoesTeamNameExist(teamname2));
    }

    @org.junit.jupiter.api.Test
    void DoesTeamNameExistTest2() {
        assertFalse(data.DoesTeamNameExist(teamname1));
        data.storeteamdata(teamname1, teamties1, teamwins1, teamlosses1);
        assertTrue(data.DoesTeamNameExist(teamname1));
    }

    @org.junit.jupiter.api.Test
    void DoesTeamNameExistTest6() {
        assertFalse(data.DoesTeamNameExist(teamname2));
        data.storeteamdata(teamname2, teamties1, teamwins1, teamlosses1);
        assertTrue(data.DoesTeamNameExist(teamname2));
    }

    @org.junit.jupiter.api.Test
    void DoesTeamNameExistTest3() {
        data.storeteamdata(teamname1, teamties1, teamwins1, teamlosses1);
        data.storeteamdata(teamname2, teamties2, teamwins2, teamlosses2);
        assertTrue(data.DoesTeamNameExist(teamname1));
        assertTrue(data.DoesTeamNameExist(teamname2));
    }

    @org.junit.jupiter.api.Test
    void StorePlayerInTeamTest1() {
        assertEquals(0, data.teamplayers.size());
        data.storeteamdata(teamname1, teamties1,teamwins1,teamlosses1);
        boolean success = data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers, player1_freethrow);
        assertTrue(success);
        assertEquals(1, data.teamplayers.size());
        HashMap<String, Player> players = data.teamplayers.get(teamname1);
        assertEquals(data.teamplayers.get(teamname1), players);
    }

    @org.junit.jupiter.api.Test
    void StorePlayerInTeamTest2() {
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
    void StoreAlreadyExistingPlayerInTeam1Test() {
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
    void RemovePlayerFromTeam1Test() {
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
    void RemoveNonExistentPlayerFromTeam1Test() {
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
    void RemovePlayerTest() {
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
    void DoesPlayerExistTest() {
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
    void DoesTeamNameExistTest4() {
        assertEquals(0, data.getallteams().size());
        data.storeteamdata(teamname1, teamties1, teamwins1, teamlosses1);
        assertTrue(data.DoesTeamNameExist(teamname1));
    }

    @org.junit.jupiter.api.Test
    void DoesTeamNameExistTest5() {
        assertEquals(0, data.getallteams().size());
        data.storeteamdata(teamname1, teamties1, teamwins1, teamlosses1);
        assertFalse(data.DoesTeamNameExist(teamname2));
    }

    @org.junit.jupiter.api.Test
    void MostsScoringPlayerTest1() {
        data.storeteamdata("The Birinders", 1,1,1);
        data.storeteamdata("The Suns", 2,2,2);
        data.storeteamdata(teamname1, 3,3,3);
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

    @org.junit.jupiter.api.Test
    void MostsScoringPlayerTest2() {
        assertEquals(0, data.teamplayers.size());
        data.storeteamdata(teamname2, teamties2,teamwins2,teamlosses2);
        data.storeteamdata(teamname1,teamties1,teamwins1,teamlosses1);
        boolean success = data.storeplayerinteam(teamname2, player2_name, player2_age, player2_2pointers, player2_3pointers, player2_freethrows);
        assertTrue(success);
        assertEquals(1, data.teamplayers.size());
        boolean success2 = data.storeplayerinteam(teamname2, player2_name, player2_age, player2_2pointers, player2_3pointers, player2_freethrows);
        assertFalse(success2);
        assertEquals(1, data.teamplayers.size());
        boolean success3 = data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers, player1_freethrow);
        assertTrue(success3);
        assertEquals(2, data.teamplayers.size());
        ArrayList<ArrayList<Object>> actual_ans = data.getmostscoringplayers();
        ArrayList<ArrayList<Object>> expected_ans = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1, player2_name, 46)),
                new ArrayList<>(Arrays.asList(2, player1_name, 45))
        ));
        assertEquals(expected_ans, actual_ans);
    }



    @org.junit.jupiter.api.Test
    void MostsScoringTeamsTest1() {
        assertEquals(0, data.teamplayers.size());
        data.storeteamdata("The Suns",1,1,1);
        data.storeteamdata(teamname1,2,2,2);
        data.storeteamdata("JetBrains",3,3,3);
        boolean success = data.storeplayerinteam("The Suns", "Ajminder", 25, 2, 3, 4);//17
        assertTrue(success);
        boolean success2 = data.storeplayerinteam("The Suns", "Rehan", 21, 4, 3, 5);//22
        assertTrue(success2);
        boolean success3 = data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers, player1_freethrow);//45
        assertTrue(success3);
        boolean success4 = data.storeplayerinteam(teamname1, player2_name, player2_age, player2_2pointers, player2_3pointers, player2_freethrows);//46
        assertTrue(success4);
        boolean success5 = data.storeplayerinteam("JetBrains", "Josh", 34, 6, 9, 1);
        assertTrue(success5);
        boolean success6 = data.storeplayerinteam("JetBrains", "Nick", 22, 3, 4, 2);
        assertTrue(success6);
        ArrayList<ArrayList<Object>> actual_ans = data.gethighestscoringteam();
        ArrayList<ArrayList<Object>> expected_ans = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1, teamname1, 91)),
                new ArrayList<>(Arrays.asList(2, "JetBrains", 60)),
                new ArrayList<>(Arrays.asList(3, "The Suns", 39))
        ));
        assertEquals(expected_ans, actual_ans);
    }

    @org.junit.jupiter.api.Test
    void MostsScoringTeamsTest2() {
        assertEquals(0, data.teamplayers.size());
        data.storeteamdata("The Suns",1,1,1);
        data.storeteamdata(teamname1,2,2,2);
        data.storeteamdata("JetBrains",3,3,3);
        boolean success = data.storeplayerinteam("The Suns", "Ajminder", 25, 2, 3, 4);//17
        assertTrue(success);
        boolean success2 = data.storeplayerinteam("The Suns", "Rehan", 21, 4, 3, 5);//22
        assertTrue(success2);
        boolean success3 = data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers, player1_freethrow);//45
        assertTrue(success3);
        boolean success4 = data.storeplayerinteam(teamname1, player2_name, player2_age, player2_2pointers, player2_3pointers, player2_freethrows);//46
        assertTrue(success4);
        boolean success5 = data.storeplayerinteam("The Suns", "Ajminder", 25, 2, 3, 4);
        assertFalse(success5);
        ArrayList<ArrayList<Object>> actual_ans = data.gethighestscoringteam();
        ArrayList<ArrayList<Object>> expected_ans = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1, teamname1, 91)),
                new ArrayList<>(Arrays.asList(2, "The Suns", 39)),
                new ArrayList<>(Arrays.asList(3, "JetBrains", 0))
        ));
        assertEquals(expected_ans, actual_ans);
    }

    @org.junit.jupiter.api.Test
    void MostsScoringTeamsTest4() {
        assertEquals(0, data.teamplayers.size());
        data.storeteamdata("The Suns",1,1,1);
        data.storeteamdata(teamname1,2,2,2);
        data.storeteamdata("JetBrains",3,3,3);
        boolean success = data.storeplayerinteam("The Suns", "Ajminder", 25, 2, 3, 4);//17
        assertTrue(success);
        boolean success2 = data.storeplayerinteam("The Suns", "Rehan", 21, 4, 3, 5);//22
        assertTrue(success2);
        boolean success3 = data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers, player1_freethrow);//45
        assertTrue(success3);
        boolean success4 = data.storeplayerinteam(teamname1, player2_name, player2_age, player2_2pointers, player2_3pointers, player2_freethrows);//46
        assertTrue(success4);
        boolean success5 = data.storeplayerinteam("The Suns", "Ajminder", 25, 2, 3, 4);
        assertFalse(success5);
        ArrayList<ArrayList<Object>> actual_ans = data.gethighestscoringteam();
        ArrayList<ArrayList<Object>> expected_ans = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1, teamname1, 91)),
                new ArrayList<>(Arrays.asList(2, "The Suns", 39)),
                new ArrayList<>(Arrays.asList(3, "JetBrains", 0))
        ));
        assertEquals(expected_ans, actual_ans);
    }


    @org.junit.jupiter.api.Test
    void PlayeraAgeCategoryTest1() {
        assertEquals(0, data.teamplayers.size());
        data.storeteamdata("The Suns",1,1,1);
        data.storeteamdata(teamname1,2,2,2);
        boolean success = data.storeplayerinteam("The Suns", "Ajminder", 25, 2, 3, 4);//17
        assertTrue(success);
        boolean success2 = data.storeplayerinteam("The Suns", "Rehan", 21, 4, 3, 5);//22
        assertTrue(success2);
        boolean success3 = data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers, player1_freethrow);//45
        assertTrue(success3);
        boolean success4 = data.storeplayerinteam(teamname1, player2_name, player2_age, player2_2pointers, player2_3pointers, player2_freethrows);//46
        assertTrue(success4);
        ArrayList<ArrayList<Object>> actual_ans = data.getplayeragecategory();
        ArrayList<ArrayList<Object>> expected_ans = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1, "Rehan", 21)),
                new ArrayList<>(Arrays.asList(2, "Ajminder", 25)),
                new ArrayList<>(Arrays.asList(3, player2_name, 26)),
                new ArrayList<>(Arrays.asList(4, player1_name, 30))
        ));
        assertEquals(expected_ans, actual_ans);
    }

    @org.junit.jupiter.api.Test
    void PlayeraAgeCategoryTest2() {
        assertEquals(0, data.teamplayers.size());
        data.storeteamdata("The Suns",1,1,1);
        data.storeteamdata(teamname1,2,2,2);
        boolean success = data.storeplayerinteam("The Suns", "Ajminder", 27, 2, 3, 4);//17
        assertTrue(success);
        boolean success2 = data.storeplayerinteam("The Suns", "Rehan", 25, 4, 3, 5);//22
        assertTrue(success2);
        boolean success3 = data.storeplayerinteam("The Suns", "Rehan", 28, 4, 3, 5);//22
        assertFalse(success3);
        boolean success4 = data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers, player1_freethrow);//45
        assertTrue(success4);
        boolean success5 = data.storeplayerinteam(teamname1, player2_name, player2_age, player2_2pointers, player2_3pointers, player2_freethrows);//46
        assertTrue(success5);
        ArrayList<ArrayList<Object>> actual_ans = data.getplayeragecategory();
        ArrayList<ArrayList<Object>> expected_ans = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1, "Rehan", 25)),
                new ArrayList<>(Arrays.asList(2, player2_name, 26)),
                new ArrayList<>(Arrays.asList(3, "Ajminder", 27)),
                new ArrayList<>(Arrays.asList(4, player1_name, 30))
        ));
        assertEquals(expected_ans, actual_ans);
    }

    @org.junit.jupiter.api.Test
    void PlayeraAgeCategoryTest3() {
        assertEquals(0, data.teamplayers.size());
        data.storeteamdata("The Suns",1,1,1);
        data.storeteamdata(teamname1,2,2,2);
        boolean success = data.storeplayerinteam("The Suns", "Ajminder", 25, 2, 3, 4);//17
        assertTrue(success);
        boolean success2 = data.storeplayerinteam("The Suns", "Rehan", 25, 4, 3, 5);//22
        assertTrue(success2);
        boolean success3 = data.storeplayerinteam(teamname1, player1_name, 25, player1_2pointers, player1_3pointers, player1_freethrow);//45
        assertTrue(success3);
        boolean success4 = data.storeplayerinteam(teamname1, player2_name, player2_age, player2_2pointers, player2_3pointers, player2_freethrows);//46
        assertTrue(success4);
        ArrayList<ArrayList<Object>> actual_ans = data.getplayeragecategory();
        ArrayList<ArrayList<Object>> expected_ans = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1, player1_name, 25)),
                new ArrayList<>(Arrays.asList(2, "Rehan", 25)),
                new ArrayList<>(Arrays.asList(3, "Ajminder", 25)),
                new ArrayList<>(Arrays.asList(4, player2_name, 26))
        ));
        assertEquals(expected_ans, actual_ans);
    }

    @org.junit.jupiter.api.Test
    void WinPercentTest1() {
        assertEquals(0,data.teams.size());
        data.storeteamdata(teamname1,teamties1,teamwins1,teamlosses1);
        assertEquals(1,data.teams.size());
        data.storeteamdata("Angels", 7, 7, 2);
        assertEquals(2,data.teams.size());
        data.storeteamdata("JetBrains", 3,7,3);
        assertEquals(3,data.teams.size());
        ArrayList<ArrayList<Object>> actual_ans = data.getwinpercentlist();
        ArrayList<ArrayList<Object>> expected_ans = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1, "JetBrains", 7, 13, 0.5384615384615384)),
                new ArrayList<>(Arrays.asList(2, "Angels", 7, 16, 0.4375)),
                new ArrayList<>(Arrays.asList(3, teamname1, teamwins1, 9, 0.3333333333333333))
        ));
        assertEquals(expected_ans, actual_ans);
    }

    @org.junit.jupiter.api.Test
    void WinPercentTest4() {
        assertEquals(0,data.teams.size());
        data.storeteamdata(teamname1,teamties1,teamwins1,teamlosses1);
        assertEquals(1,data.teams.size());
        data.storeteamdata("Angels", 7, 7, 2);
        assertEquals(2,data.teams.size());
        data.storeteamdata("JetBrains", 3,7,3);
        assertEquals(3,data.teams.size());
        ArrayList<ArrayList<Object>> actual_ans = data.getwinpercentlist();
        ArrayList<ArrayList<Object>> expected_ans = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1, "JetBrains", 7, 13, 0.5384615384615384)),
                new ArrayList<>(Arrays.asList(2, "Angels", 7, 16, 0.4375)),
                new ArrayList<>(Arrays.asList(3, teamname1, teamwins1, 9, 0.3333333333333333))
        ));
        assertEquals(expected_ans, actual_ans);
    }

    @org.junit.jupiter.api.Test
    void WinPercentTest2() {
        assertEquals(0,data.teams.size());
        data.storeteamdata(teamname1,teamties1,teamwins1,teamlosses1);
        assertEquals(1,data.teams.size());
        data.storeteamdata(teamname2, teamties2, teamwins2, teamlosses2);
        assertEquals(2,data.teams.size());
        data.storeteamdata("AnotherOne", 4,9,3);
        assertEquals(3,data.teams.size());
        ArrayList<ArrayList<Object>> actual_ans = data.getwinpercentlist();
        ArrayList<ArrayList<Object>> expected_ans = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1, "AnotherOne", 9, 16, 0.5625)),
                new ArrayList<>(Arrays.asList(2, teamname2, teamwins2, 9, 0.3333333333333333)),
                new ArrayList<>(Arrays.asList(3, teamname1, teamwins1, 9, 0.3333333333333333))
        ));
        assertEquals(expected_ans, actual_ans);
    }

    @org.junit.jupiter.api.Test
    void WinPercentTest3() {
        assertEquals(0,data.teams.size());
        data.storeteamdata(teamname1,teamties1,teamwins1,teamlosses1);
        assertEquals(1,data.teams.size());
        data.storeteamdata("Devils", 6, 6, 9);
        assertEquals(2,data.teams.size());
        data.storeteamdata(teamname3, teamties3,teamwins3,teamlosses3);
        assertEquals(3,data.teams.size());
        ArrayList<ArrayList<Object>> actual_ans = data.getwinpercentlist();
        ArrayList<ArrayList<Object>> expected_ans = new ArrayList<>(Arrays.asList(
                new ArrayList<>(Arrays.asList(1, teamname1, teamwins1, 9, 0.3333333333333333)),
                new ArrayList<>(Arrays.asList(2, "Devils", 6, 21, 0.2857142857142857)),
                new ArrayList<>(Arrays.asList(3, teamname3, teamwins3, 0, 0.0))
        ));
        assertEquals(expected_ans, actual_ans);
    }

    @org.junit.jupiter.api.Test
    void SumOfAllStatsOfTheleagueTest1() {
        data.storeteamdata(teamname1, teamties1, teamwins1, teamlosses1);
        data.storeteamdata(teamname2, teamties2, teamwins2, teamlosses2);
        data.storeteamdata("The Suns", 8, 7, 8);
        data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers, player1_freethrow);
        data.storeplayerinteam(teamname1, player2_name, player2_age, player2_2pointers, player2_3pointers, player2_freethrows);
        data.storeplayerinteam(teamname2, "Rehan", 22, 4, 6, 12);
        data.storeplayerinteam(teamname2, "Jashan", 25, 7, 9, 7);
        data.storeplayerinteam("The Suns", "Josh", 26, 7, 2, 19);
        data.storeplayerinteam("The Suns", "Jake", 19, 9, 10, 4);
        ArrayList<Object> actual_ans = data.getsumofallstatsoftheleague();
        ArrayList<Object> expected_ans = new ArrayList<>(Arrays.asList(3, 6, 13, 14, 14, 268));
        assertEquals(expected_ans, actual_ans);
    }

    @org.junit.jupiter.api.Test
    void SumOfAllStatsOfTheleagueTest2() {
        data.storeteamdata(teamname1, teamties1, teamwins1, teamlosses1);
        data.storeteamdata(teamname2, teamties2, teamwins2, teamlosses2);
        data.storeplayerinteam(teamname1, player1_name, player1_age, player1_2pointers, player1_3pointers, player1_freethrow);
        data.storeplayerinteam(teamname1, player2_name, player2_age, player2_2pointers, player2_3pointers, player2_freethrows);
        data.storeplayerinteam(teamname2, "Nathan", 40, 1, 3, 5);
        data.storeplayerinteam(teamname2, "Emily", 23, 10, 2, 10);
        ArrayList<Object> actual_ans = data.getsumofallstatsoftheleague();
        ArrayList<Object> expected_ans = new ArrayList<>(Arrays.asList(2, 4, 6, 6, 6, 143));
        assertEquals(expected_ans, actual_ans);
    }
}


