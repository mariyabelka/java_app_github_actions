import java.util.Locale;

public class Pace {
    static String calculate(int meters, int seconds) {
        if (meters <= 0 || seconds <= 0) {
            throw new IllegalArgumentException("Distance and time must be positive.");
        }
        long pace = Math.round(seconds * 1000.0 / meters);
        return String.format(Locale.ROOT, "%d:%02d min/km", pace / 60, pace % 60);
    }

    public static void main(String[] args) {
        try {
            if (args.length != 2) {
                throw new IllegalArgumentException();
            }
            System.out.println(calculate(Integer.parseInt(args[0]), Integer.parseInt(args[1])));
        } catch (IllegalArgumentException e) {
            System.err.println("Usage: java -jar pace.jar <meters> <seconds> (positive integers)");
            System.exit(1);
        }
    }
}
