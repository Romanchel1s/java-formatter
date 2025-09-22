package it.sevenbits.formatter.processing;

import java.io.IOException;

/**
 *  Интерфейс описывающий посимвольную запись в поток
 */
public interface IWriter extends AutoCloseable {
    /**
     * Записывает символ в поток.
     *
     * @param symbol символ для записи.
     * @throws IOException если произошла ошибка ввода/вывода при записи символа.
     */
    void write(char symbol) throws IOException;
    /**
     * Closes the thread, releasing any resources associated with it.
     * @throws IOException OException if an I/O error occurs while closing the thread.
     */
    void close() throws  IOException;
}
