//680610748 Nattawut Khunwaen
public class HealthRecord {
    private int height;
    private static final int MIN_PERMITTED_HEIGHT = 30;
    private static final int MAX_PERMITTED_HEIGHT = 275;
    private static final int DEFAULT_HEIGHT = 165;

    // start tallest at min and shortest at max so the first valid height updates both
    private static int tallestHeight = MIN_PERMITTED_HEIGHT;
    private static int shortestHeight = MAX_PERMITTED_HEIGHT;

    private static int counter = 0;       // count number of objects
    private static double averageHeight;  // track average height

    public HealthRecord(int height) {
        this.setHeight(height);
        counter++; // increase after setHeight so counter is still the previous count (n) inside it
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        // use default height if the value is out of range
        if (MIN_PERMITTED_HEIGHT <= height && height <= MAX_PERMITTED_HEIGHT)
            this.height = height;
        else
            this.height = DEFAULT_HEIGHT;

        // update tallest and shortest heights
        if (this.height > tallestHeight) {
            tallestHeight = this.height;
        }
        if (this.height < shortestHeight) {
            shortestHeight = this.height;
        }

        // update average: y' = (y*n + x)/(n+1), uses the validated height
        averageHeight = (averageHeight * counter + this.height) / (counter + 1);
    }

    public static int getTallestHeight() {
        return tallestHeight;
    }

    public static int getShortestHeight() {
        return shortestHeight;
    }

    public static double getAverageHeight() {
        return averageHeight;
    }

    public String getDetails() {
        return "Height (cm): " + getHeight();
    }

    public static void displayClassDetails() {
        System.out.println("The tallest height (cm): " + getTallestHeight());
        System.out.println("The shortest height (cm): " + getShortestHeight());
        System.out.printf("The average height (cm): %.2f%n", getAverageHeight());
    }
}