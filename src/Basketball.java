
/**
 * Name: Henis Patel, Jashan Bhinder, Rehan Ahmed
 * Date: April 11, 2024
 * Tutorial: 04
 */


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

    //abstract method to be implemented by subclasses for custom comparison
    public abstract int getComparableValue();

    @Override
    public int compareTo(Basketball otherEntity) {
        //compare based on the custom comparison value
        return Integer.compare(this.getComparableValue(), otherEntity.getComparableValue());
    }
}
