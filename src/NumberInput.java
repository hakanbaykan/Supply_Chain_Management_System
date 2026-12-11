public class NumberInput {

    static int parseInt(String text) {
        return Integer.parseInt(text.trim());
    }

    // Rejects "NaN" and "Infinity", which Double.parseDouble would otherwise accept.
    static double parseDouble(String text) {
        double value = Double.parseDouble(text.trim());
        if (!Double.isFinite(value)) {
            throw new NumberFormatException("Not a finite number: " + text);
        }
        return value;
    }
}
