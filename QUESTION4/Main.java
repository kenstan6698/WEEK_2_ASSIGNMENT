public class Main {
    public static String normalizeCode(String raw) {
        String trimmed = raw.trim();
        return trimmed.substring(0, 3).toUpperCase() + trimmed.substring(3);
    }

    public static String validateAndFormat(String code) {
        if (code.length() != 13) {
            return "Invalid: code must be exactly 13 characters";
        }

        for (int index = 0; index < 3; index++) {
            if (!Character.isLetter(code.charAt(index))) {
                return "Invalid: publisher code must be 3 letters";
            }
        }

        for (int index = 3; index < code.length(); index++) {
            if (!Character.isDigit(code.charAt(index))) {
                return "Invalid: year and catalog number must be digits";
            }
        }

        StringBuilder displayLine = new StringBuilder();
        displayLine.append("[")
                .append(code.substring(0, 3))
                .append("] YEAR: ")
                .append(code.substring(3, 7))
                .append(" | CATALOG: ")
                .append(code.substring(7));
        return displayLine.toString();
    }

    public static void main(String[] args) {
        String[] rawCodes = {" pen2026004251 ", "12N2026004251"};

        for (String rawCode : rawCodes) {
            String normalizedCode = normalizeCode(rawCode);
            System.out.println(validateAndFormat(normalizedCode));
        }
    }
}
