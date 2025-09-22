package it.sevenbits.formatter;

import java.io.IOException;
import org.mockito.Mockito;

import it.sevenbits.formatter.processing.*;
import it.sevenbits.formatter.formatter.Formatter;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.*;



public class FormatterTest {
    private Formatter formatter;
    private IReader ireader;
    private IWriter iwriter;

    @Before
    public void setUp() {
        this.formatter = new Formatter();
        this.iwriter = Mockito.mock(IWriter.class);
        this.ireader = Mockito.mock(IReader.class);
    }

    @Test
    public void testFormat() throws IOException {
        String code1 = "aaa { bbbb; ccc;}";
        IReader reader1 = new ReadBySymbolForString(code1);
        IWriter writer1 = new StringWriter();
        formatter.format(reader1, writer1);
        String corectCode = "aaa {\n" +
                "    bbbb;\n" +
                "    ccc;\n" +
                "}";
        assertEquals("incorrect formatting", ((StringWriter) writer1).getResult(),corectCode);
    }

    @Test(expected = IllegalStateException.class)
    public void nothingToRead() throws  IllegalStateException, IOException{
        IReader reader = new ReadBySymbolForString("");
        IWriter writer = new StringWriter();
        formatter.format(reader, writer);
    }
    @Test(expected =  IOException.class)
    public void noSuchFileOrDirectory() throws  IOException{
        IReader reader = new FileReader("/home/roman/hahaha.txt");
        IWriter writer = new FileWriter("home/roman/hehehe.txt");
        formatter.format(reader, writer);
    }
}
