package it.sevenbits.formatter;

import it.sevenbits.formatter.lexer.ILexer;
import it.sevenbits.formatter.lexer.Lexer;
import it.sevenbits.formatter.processing.*;
import it.sevenbits.formatter.token.IToken;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;

public class SMLexerTest {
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
    public void correctReadBracket() throws IOException {
        when(reader.read()).thenReturn('}');
        IToken token = lexer.getNextToken();
        Assert.assertEquals(token.getName(), "CLOSE_BRACKET");
    }

    @Test
    public void correctReadString() throws IOException {
        when(reader.read()).thenReturn('"').thenReturn('A').thenReturn('b').thenReturn('"');
        IToken token = lexer.getNextToken();
        Assert.assertEquals(token.getName(), "STRING");
    }

    @Test
    public void correctReadWord() throws IOException {
        when(reader.read()).thenReturn('C').thenReturn('A').thenReturn('b').thenReturn('R').thenReturn(':');
        IToken token = lexer.getNextToken();
        Assert.assertEquals(token.getName(), "WORD");
    }

    @Test
    public void correctReadUnknown() throws IOException {
        when(reader.read()).thenReturn('?').thenReturn('A').thenReturn('b').thenReturn('R').thenReturn(':');
        IToken token = lexer.getNextToken();
        Assert.assertEquals(token.getName(), "UNKNOWN");
    }
    @Test
    public void correctReadIf() throws IOException {
        when(reader.read()).thenReturn('i').thenReturn('f').thenReturn(' ').thenReturn('R').thenReturn(':');
        IToken token = lexer.getNextToken();
        Assert.assertEquals(token.getName(), "IF_OPERATOR");

    }
}
