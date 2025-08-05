public class TrainingModule {
    String title;
    int durationInHrs;

    // Parameterized Constructor
    public TrainingModule(String title, int durationInHrs) {
        this.title = title;
        this.durationInHrs = durationInHrs;
    }

    // Default Constructor
    public TrainingModule() {
        this("No Title", 0);
    }
}
