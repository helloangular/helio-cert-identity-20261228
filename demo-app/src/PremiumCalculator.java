/** A tiny example service for the Helio Jenkins release. No customer data and no real tariff. */
public final class PremiumCalculator {
    private PremiumCalculator() {}

    /** Yearly premium in cents: a base rate per 1,000 of cover, plus 2 percent for each year of age over 30. */
    static long yearlyCents(long cover, int age) {
        if (cover <= 0 || age < 18 || age > 80) throw new IllegalArgumentException("cover must be positive and age 18 to 80");
        long base = cover / 1000 * 125;
        return base + base * 2 * Math.max(0, age - 30) / 100;
    }

    public static void main(String[] args) {
        System.out.println("Example premium for 100000 at age 40: " + yearlyCents(100_000, 40) + " cents a year");
    }
}
