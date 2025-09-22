package it.sevenbits.formatter.processing;

import java.io.IOException;

/**
 * Интерфейс описывающий посимвольное чтение из потока.
 */
public interface IReader extends AutoCloseable {
    /**
     * Проверяет, есть ли ещё символ на чтение в потоке.
     *
     * @return true, если есть следующий символ, false в противном случае.
     * @throws IOException если произошла ошибка ввода/вывода при проверке наличия следующего символа.
     */
    boolean hasNext() throws IOException;

    /**
     * Читает символ из потока.
     *
     * @return прочитанный символ.
     * @throws IOException если произошла ошибка ввода/вывода при чтении символа.
     * @throws IllegalStateException если метод вызывается, когда hasNext() возвращает false.
     */
    char read() throws IOException, IllegalStateException;
    /**
     * Closes the thread, releasing any resources associated with it.
     *
     * @throws IOException if an I/O error occurs while closing the thread.
     */
    void close() throws IOException;
}
