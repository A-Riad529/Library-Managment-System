public class DVD extends Item {

    private static final double DAILY_LATE_FEE = 2.0;

    private int duration; // in minutes

    public DVD() {
        super();
        this.duration = 1;
    }

    public DVD(String id, String title, int duration) {
        super(id, title);
        setDuration(duration);
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        if (duration <= 0) {
            throw new IllegalArgumentException("Duration must be a positive number of minutes.");
        }
        this.duration = duration;
    }

    @Override
    public double calculateLateFee(int daysLate) {
        if (daysLate <= 0) return 0;
        return daysLate * DAILY_LATE_FEE;
    }

    @Override
    public String toString() {
        return super.toString() + " | Duration: " + duration + " min";
    }
}
