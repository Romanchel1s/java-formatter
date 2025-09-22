package it.sevenbits.formatter.formatter;

import it.sevenbits.formatter.formatter.sm.formattercommands.FormatterCommandTransition;
import it.sevenbits.formatter.formatter.sm.formattercommands.IFormatterCommand;
import it.sevenbits.formatter.formatter.sm.formatterstates.FormatterMemory;
import it.sevenbits.formatter.formatter.sm.formatterstates.FormatterStateTransition;
import it.sevenbits.formatter.lexer.ILexer;
import it.sevenbits.formatter.lexer.ILexerFactory;
import it.sevenbits.formatter.lexer.LexerFactory;
import it.sevenbits.formatter.processing.IReader;
import it.sevenbits.formatter.processing.IWriter;
import it.sevenbits.formatter.token.IToken;
import it.sevenbits.formatter.tools.State;

import java.io.IOException;

/**
 * Форматор для кода
 */
public class Formatter implements IFormatter {
    private ILexerFactory lexerFactory = new LexerFactory();
    private final FormatterCommandTransition commandTransition;
    private final FormatterStateTransition stateTransition;
    /**
     * Конструктор для форматора
     */
    public Formatter() {
        this.commandTransition = new FormatterCommandTransition();
        this.stateTransition = new FormatterStateTransition();
    }

    /**
     * Метод форматирующий код.
     * @param reader экземпляр IReader
     * @param writer экземпляр IWriter
     * @throws IOException проблема чтения или записи
     */
    public void format(final IReader reader, final IWriter writer) throws IOException {
        ILexer lexer = lexerFactory.createLexer(reader);
        IToken currentToken = lexer.getNextToken();
        FormatterMemory fm = new FormatterMemory();
        State currentState = stateTransition.getStartState();

        while (lexer.hasMoreTokens()) {
            IToken nextToken = lexer.getNextToken();
            while (nextToken.getName().equals("SPACE")) {
                if (lexer.hasMoreTokens()) {
                    nextToken = lexer.getNextToken();
                }
            }

            IFormatterCommand cmd = commandTransition.nextCommand(currentState, currentToken);

            cmd.execute(currentToken, nextToken, writer, fm);

            currentState = stateTransition.nextState(currentState, currentToken);
            currentToken = nextToken;
        }
        writer.write(currentToken.getLexeme().toCharArray()[0]);
    }
}
