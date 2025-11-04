import java.util.Comparator;

/**
 * Name: Henis Patel, Jashan Bhinder, Rehan Ahmed
 * Date: April 11, 2024
 * Tutorial: 04
 */


/**
 * using the team comparator
 */
public class TeampointsComparator implements Comparator<Integer> {

    @Override
    public int compare(Integer points1, Integer points2) {
        //compare total points in descending order
        return Integer.compare(points1, points2);
    }
}
