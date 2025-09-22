package it.sevenbits.formatter.lexer;

import it.sevenbits.formatter.lexer.ILexer;
import it.sevenbits.formatter.lexer.sm.SymbolBuffer;
import it.sevenbits.formatter.lexer.sm.lexercommands.ILexerCommand;
import it.sevenbits.formatter.lexer.sm.lexercommands.ILexerCommandTransition;
import it.sevenbits.formatter.lexer.sm.lexerstates.LexerStateTransition;
import it.sevenbits.formatter.processing.IReader;
import it.sevenbits.formatter.token.IToken;
import it.sevenbits.formatter.token.Token;
import it.sevenbits.formatter.tools.State;

import java.io.IOException;

/**
 * Simple implementation of IReader interface using SM
 */
public class Lexer implements ILexer {
    private IReader reader;
    private final ILexerCommandTransition commandTransition;
    private final LexerStateTransition stateTransition;
    private SymbolBuffer symbolBuffer;


    /**
     * Constructor for default Lexer
     *
     * @param reader reader the reader used for processing the source code.
     * @throws IOException if IReader throws Exception
     */
    public Lexer(final IReader reader) throws IOException {
        this.reader = reader;
        this.commandTransition = new ILexerCommandTransition();
        this.stateTransition = new LexerStateTransition();
        this.symbolBuffer = new SymbolBuffer();
    }

    @Override
    public IToken getNextToken() throws IOException {
        State startState = stateTransition.getStartState();
        StringBuilder sb = new StringBuilder();
        char currentSymbol;

        if (symbolBuffer.isEmpty()) {
            currentSymbol = reader.read();
        } else {
            currentSymbol = symbolBuffer.getFromBuffer();
        }


        State currentState = stateTransition.nextState(startState, currentSymbol);

        ILexerCommand cmd = commandTransition.nextCommand(currentState);
        cmd.execute(sb, currentSymbol, reader, symbolBuffer);
        IToken token = new Token(sb.toString());
        return  token;
    }
    @Override
    public boolean hasMoreTokens() throws  IOException {
        return reader.hasNext();
    }
}
