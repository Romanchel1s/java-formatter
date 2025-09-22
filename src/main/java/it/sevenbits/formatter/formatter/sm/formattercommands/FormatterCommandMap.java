package it.sevenbits.formatter.formatter.sm.formattercommands;

import it.sevenbits.formatter.formatter.sm.formattercommands.afterParenthesisCommands.WriteAfterParenthesisStringCommand;
import it.sevenbits.formatter.formatter.sm.formattercommands.afterParenthesisCommands.WriteAfterParenthesisWordCommand;
import it.sevenbits.formatter.formatter.sm.formattercommands.afterWordCommands.WriteAfterWordEqualCommand;
import it.sevenbits.formatter.formatter.sm.formattercommands.afterWordCommands.WriteAfterWordOpenBracketCommand;
import it.sevenbits.formatter.formatter.sm.formattercommands.afterWordCommands.WriteAfterWordSemicolonCommand;
import it.sevenbits.formatter.formatter.sm.formattercommands.afterWordCommands.WriteSecondWordCommand;
import it.sevenbits.formatter.formatter.sm.formattercommands.afterWordCommands.WriteAfterWordSingleSymbolCommand;
import it.sevenbits.formatter.tools.Pair;
import it.sevenbits.formatter.tools.State;

import java.util.HashMap;
import java.util.Map;

/**
 * Mapping of states and token names to corresponding formatter commands.
 * Provides a way to retrieve the appropriate formatter command for a given state and token name.
 */
public class FormatterCommandMap {
    private final State writeState = new State("WRITE_STATE");
    private final State afterWordState = new State("WRITE_AFTER_WORD_STATE");
    private final State afterOpenParenthesisState = new State("WRITE_AFTER_PARENTHESIS_STATE");
    private final Map<Pair<State, String>, IFormatterCommand> commands;
    /**
     * Constructs a FormatterCommandMap and initializes the mapping of states and token names to formatter commands.
     */
    FormatterCommandMap() {
        commands = new HashMap<>();

        commands.put(new Pair<>(writeState, "SPACE"), new IgnoreCommand());
        commands.put(new Pair<>(writeState, "CLOSE_BRACKET"), new WriteCloseBracketCommand());
        commands.put(new Pair<>(writeState, "CLOSE_PARENTHESIS"), new WriteCloseParenthesisCommand());
        commands.put(new Pair<>(writeState, "CLOSE_SQUARE_BRACKET"), new WriteCloseSquareBracketCommand());
        commands.put(new Pair<>(writeState, "EQUALS"), new WriteEqualsCommand());
        commands.put(new Pair<>(writeState, "OPEN_BRACKET"), new WriteOpenBracketCommand());
        commands.put(new Pair<>(writeState, "SEMICOLON"), new WriteSemicolonCommand());
        commands.put(new Pair<>(writeState, "OPEN_SQUARE_BRACKET"), new WriteSingleSymbolCommand());
        commands.put(new Pair<>(writeState, "OPEN_PARENTHESIS"), new WriteSingleSymbolCommand());
        commands.put(new Pair<>(writeState, "STRING"), new WriteStringCommand());
        commands.put(new Pair<>(writeState, "WORD"), new WriteWordCommand());
        commands.put(new Pair<>(writeState, "IF_OPERATOR"), new WriteIfOperatorCommand());

        commands.put(new Pair<>(afterWordState, "WORD"), new WriteSecondWordCommand());
        commands.put(new Pair<>(afterWordState, "OPEN_BRACKET"), new WriteAfterWordOpenBracketCommand());
        commands.put(new Pair<>(afterWordState, "SEMICOLON"), new WriteAfterWordSemicolonCommand());
        commands.put(new Pair<>(afterWordState, "EQUALS"), new WriteAfterWordEqualCommand());
        commands.put(new Pair<>(afterWordState, "OPEN_PARENTHESIS"), new WriteAfterWordSingleSymbolCommand());
        commands.put(new Pair<>(afterWordState, "CLOSE_PARENTHESIS"), new WriteAfterWordSingleSymbolCommand());
        commands.put(new Pair<>(afterWordState, "OPEN_SQUARE_BRACKET"), new WriteSingleSymbolCommand());
        commands.put(new Pair<>(afterWordState, "CLOSE_SQUARE_BRACKET"), new WriteSingleSymbolCommand());


        commands.put(new Pair<>(afterOpenParenthesisState, "WORD"), new WriteAfterParenthesisWordCommand());
        commands.put(new Pair<>(afterOpenParenthesisState, "STRING"), new WriteAfterParenthesisStringCommand());
    }
    /**
     * Gets the formatter command associated with the given state and token name.
     * If no specific command is found, returns the default IgnoreCommand.
     *
     * @param state The current state.
     * @param name  The name of the token.
     * @return The formatter command associated with the state and token name.
     */
    public IFormatterCommand getNextCommand(final State state, final String name) {
        return commands.getOrDefault(new Pair<>(state, name), new IgnoreCommand());
    }
}
