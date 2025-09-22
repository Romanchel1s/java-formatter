package it.sevenbits.formatter;

import java.io.IOException;

import it.sevenbits.formatter.lexer.ILexer;
import it.sevenbits.formatter.lexer.Lexer;
import it.sevenbits.formatter.token.IToken;
import org.junit.Assert;
import org.mockito.Mockito;

import it.sevenbits.formatter.processing.*;
import it.sevenbits.formatter.formatter.Formatter;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.*;

public class LexerTest {
    private ILexer lexer;
    private IReader reader;

    @Before
    public void setUp() throws IOException {
        reader = Mockito.mock(IReader.class);
        lexer = new Lexer(reader);
    }

    @Test(expected =  IOException.class)
    public void nothingToRead() throws IOException {
        doThrow(IOException.class).when(reader).read();
        IToken token = lexer.getNextToken();
    }
    @Test
    public void correctRead() throws IOException {
        when(reader.hasNext()).thenReturn(true).thenReturn(false);
        when(reader.read()).thenReturn('}');
        IToken token = lexer.getNextToken();
        Assert.assertEquals(token.getName(), "CLOSE_BRACKET");
    }
}
