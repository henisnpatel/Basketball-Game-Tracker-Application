import java.util.Comparator;

public class TeampointsComparator implements Comparator<Integer> {

    @Override
    public int compare(Integer points1, Integer points2) {
        // Compare total points in descending order
        return Integer.compare(points1, points2);
    }
}
