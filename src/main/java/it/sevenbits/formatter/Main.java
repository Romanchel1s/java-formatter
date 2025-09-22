package it.sevenbits.formatter;


import it.sevenbits.formatter.formatter.IFormatter;
import it.sevenbits.formatter.processing.IReader;
import it.sevenbits.formatter.processing.IWriter;
import it.sevenbits.formatter.processing.ReadBySymbolForString;
import it.sevenbits.formatter.processing.FileReader;
import it.sevenbits.formatter.processing.FileWriter;
import it.sevenbits.formatter.processing.StringWriter;
import it.sevenbits.formatter.formatter.Formatter;

import java.io.IOException;

/**
 *  Main class
 */
public final class Main {
    /**
     * Main constructor
     */
    private Main(){}
    /**
     * Main method
     * @param args input
     * @throws IOException throws if something go wrong
     */
    public static void main(final String[] args) throws IOException  {
        Formatter formatter = new Formatter();
        String code1 = "{{{{}}}}";
        IReader reader1 = new ReadBySymbolForString(code1);
        IWriter writer1 = new StringWriter();
        formatter.format(reader1, writer1);
        System.out.println(((StringWriter) writer1).getResult() + "\n");


        String code2 = "aaa { bbbb; ccc;}";
        IReader reader2 = new ReadBySymbolForString(code2);
        IWriter writer2 = new StringWriter();
        formatter.format(reader2, writer2);
        System.out.println(((StringWriter) writer2).getResult() + "\n");


        String code3 = "aaa { bbbb; fff { trtryy; hhhh; } else { bsufg; } ccc;}";
        IReader reader3 = new ReadBySymbolForString(code3);
        IWriter writer3 = new StringWriter();
        formatter.format(reader3, writer3);
        System.out.println(((StringWriter) writer3).getResult() + "\n");

        String code4 = "public class HelloWorld { public static void main(String[] args) { System.out.println(\"Hello, World\");}}";
        IReader reader4 = new ReadBySymbolForString(code4);
        IWriter writer4 = new StringWriter();
        formatter.format(reader4, writer4);
        System.out.println(((StringWriter) writer4).getResult() + "\n");

        String code5 = "aaa { bbbb   = cccc; if  (true) {\n" +
                "\n" +
                "third=hhhh;\n" +
                "\n" +
                "\n" +
                " } else { bsufg(); } ccc;  }";

        IReader reader5 = new ReadBySymbolForString(code5);
        IWriter writer5 = new StringWriter();
        formatter.format(reader5, writer5);
        System.out.println(((StringWriter) writer5).getResult() + "\n");


        try (IReader reader = new FileReader(args[0]);
             IWriter writer = new FileWriter(args[1]);) {
            IFormatter formatterTest = new Formatter();
            formatterTest.format(reader, writer);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
