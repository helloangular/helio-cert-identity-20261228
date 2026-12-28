/** Plain Java tests, so the build needs no download. A failed check ends the build. */
public final class PremiumCalculatorTest {
    private static int run;

    private static void same(long want, long got, String what) {
        run++;
        if (want != got) throw new AssertionError(what + ": expected " + want + " but got " + got);
    }

    public static void main(String[] args) {
        same(12_500, PremiumCalculator.yearlyCents(100_000, 30), "no loading at 30");
        same(15_000, PremiumCalculator.yearlyCents(100_000, 40), "20 percent loading at 40");
        same(12_500, PremiumCalculator.yearlyCents(100_000, 18), "no loading under 30");
        boolean refused = false;
        try { PremiumCalculator.yearlyCents(0, 40); } catch (IllegalArgumentException e) { refused = true; }
        same(1, refused ? 1 : 0, "zero cover is refused");
        System.out.println(run + " tests passed");
    }
}
