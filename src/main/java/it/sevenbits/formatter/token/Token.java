package it.sevenbits.formatter.token;
/**
 * Implementation of the {@code IToken} interface representing a token with a single character lexeme.
 * The lexeme is the character that represents the token.
 */
public class Token implements IToken {
    private String lexeme;
    private TokenNames tokenNames = new TokenNames();
    private String tokenName;
    /**
     * Constructs a new Token with the specified lexeme.
     *
     * @param lexeme the character representing the lexeme of the token.
     */
    public Token(final String lexeme) {

        this.lexeme = lexeme;
        tokenName = tokenNames.getName(lexeme);
    }
    @Override
    public String getLexeme() {
        return lexeme;
    }
    @Override
    public String getName() {
        return tokenName;
    }
}
