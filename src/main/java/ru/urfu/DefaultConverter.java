package ru.urfu;

/**
 * Интерфейс для обработчиков сообщений, позволяет видоизменять входящее сообщение
 */
public interface DefaultConverter {
    /**
     * Метод, изменяющий сообщение
     *
     * @param messageFromUser сообщение от пользователя
     * @return Возвращает изменённое сообщение
     */
    public String convert(String messageFromUser);

    /**
     * Метод, возвращающий {@code true}, если сообщение пользователя корректно.
     * Возвращает {@code false} если сообщение {@code null} или {@code ""}
     *
     * @param messageFromUser сообщение пользователя
     * @return {@code boolean} валидность сообщения
     */
    public boolean isMessageValid(String messageFromUser);
}
