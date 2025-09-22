package it.sevenbits.formatter.tools;
/**
 * Helps add padding
 */
public class AddIndent {
    private static final int NUMBER_OF_SPACES = 4;
    private static final String SPACE = " ";

    /**
     *
     * @param bracketcounter number of parentheses coming before
     * @return line containing indentations
     */
    public String addIndent(final int bracketcounter) {
        StringBuilder sb = new StringBuilder();
        for (int j = 0; j <= bracketcounter * NUMBER_OF_SPACES; j++) {
            sb.append(SPACE.charAt(0));
        }
        return sb.toString();
    }
}
