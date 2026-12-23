public class Main {
    public static void main(String[] args) {
        HealthRecord student1 = new HealthRecord(120);
        System.out.println("Average after student1: " + HealthRecord.getAverageHeight());

        HealthRecord student2 = new HealthRecord(55);
        System.out.println("Average after student2: " + HealthRecord.getAverageHeight());

        HealthRecord student3 = new HealthRecord(280); // invalid, becomes 165
        System.out.println("Average after student3: " + HealthRecord.getAverageHeight());

        // Display individual records
        System.out.println(student1.getDetails()); // Expected: 120
        System.out.println(student2.getDetails()); // Expected: 55
        System.out.println(student3.getDetails()); // Expected: 165 (default, as 280 is invalid)

        // Display class statistics
        HealthRecord.displayClassDetails(); // Expected: tallest=165, shortest=55, average=113.33
    }
}