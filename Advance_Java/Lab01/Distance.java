public class Distance {
    private int feet;
    private int inches;

    public Distance(int f, int i) {
        feet = f;
        inches = i;
    }

    public Distance addDistance(Distance d) {
        int totalFeet = this.feet + d.feet;
        int totalInches = this.inches + d.inches;

        if (totalInches >= 12) {
            totalFeet += totalInches / 12;
            totalInches = totalInches % 12;
        }

        return new Distance(totalFeet, totalInches);
    }

    public void displayDistance() {
        System.out.println(feet + " feet " + inches + " inches");
    }
}