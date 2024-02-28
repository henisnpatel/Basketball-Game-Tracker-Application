import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class DataTest {
    @BeforeEach
    void Beforeeach(){
        Data.reset();
    }

    static final String name1 = "Tigerclaws";
    static final int ties1 = 3;
    static final int wins1 = 3;
    static final int losses1 = 3;

    static final String name2 = "Wolves";
    static final int ties2 = 3;
    static final int wins2 = 3;
    static final int losses2 = 3;


    @org.junit.jupiter.api.Test
    void storeteamdata() {
        assertEquals(0, Data.teams.size());
        boolean success = Data.storeteamdata(name1, ties1, wins1, losses1);
        assertTrue(success);
        assertEquals(1, Data.teams.size());
        int [] stats = Data.teams.get(name1);
        assertEquals(ties1, stats[0]);
        assertEquals(wins1, stats[1]);
        assertEquals(losses1, stats[2]);
    }
    @org.junit.jupiter.api.Test
    void store2teamdata() {
        assertEquals(0, Data.teams.size());
        boolean success = Data.storeteamdata(name1, ties1, wins1, losses1);
        assertTrue(success);
        assertEquals(1, Data.teams.size());
        int [] stats = Data.teams.get(name1);
        assertEquals(ties1, stats[0]);
        assertEquals(wins1, stats[1]);
        assertEquals(losses1, stats[2]);
        success = Data.storeteamdata(name2, ties2, wins2, losses2);
        assertTrue(success);
        assertEquals(2, Data.teams.size());
        int [] stats2 = Data.teams.get(name2);
        assertEquals(ties2, stats2[0]);
        assertEquals(wins2, stats2[1]);
        assertEquals(losses2, stats2[2]);
    }
    @org.junit.jupiter.api.Test
    void store2teamdatsameteam() {
        assertEquals(0, Data.teams.size());
        boolean success = Data.storeteamdata(name1, ties1, wins1, losses1);
        assertTrue(success);
        assertEquals(1, Data.teams.size());
        int [] stats = Data.teams.get(name1);
        assertEquals(ties1, stats[0]);
        assertEquals(wins1, stats[1]);
        assertEquals(losses1, stats[2]);
        success = Data.storeteamdata(name1, ties2, wins2, losses2);
        assertFalse(success);
        assertEquals(1, Data.teams.size());
        int [] stats2 = Data.teams.get(name1);
        assertEquals(ties2, stats2[0]);
        assertEquals(wins2, stats2[1]);
        assertEquals(losses2, stats2[2]);
    }

    @org.junit.jupiter.api.Test
    void doesTeamNameExist() {
    }

    @org.junit.jupiter.api.Test
    void storeplayerinteam() {
    }

    @org.junit.jupiter.api.Test
    void removeplayer() {
    }
}

class MenuTest{



}