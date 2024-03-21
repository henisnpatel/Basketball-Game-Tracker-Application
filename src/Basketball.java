/**
 * Parent class of the team and player classes
 */
public abstract class Basketball implements Comparable<Basketball> {
    protected String name;

    public Basketball(String name) {
        this.name = name;
    }//super constructor

    public String getName() {
        return name;
    }

    // Abstract method to be implemented by subclasses for custom comparison
    public abstract int getComparableValue();

    @Override
    public int compareTo(Basketball otherEntity) {
        // Compare based on the custom comparison value
        return Integer.compare(this.getComparableValue(), otherEntity.getComparableValue());
    }
}
