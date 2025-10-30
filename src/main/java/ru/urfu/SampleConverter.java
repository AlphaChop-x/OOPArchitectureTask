package ru.urfu;

import com.fasterxml.jackson.databind.util.Converter;

/**
 * Класс, решающий задачу преобразования сообщения пользователя под требуемый формат
 */
public class SampleConverter implements DefaultConverter {

    /**
     * Изменяет сообщение пользователя {@code messageFromUser}<br>
     *
     * @param messageFromUser сообщение пользователя
     * @return строка вида "Ваше сообщение: '{@code messageFromUser}'"
     */
    @Override
    public String convert(String messageFromUser) {
        if (isMessageValid(messageFromUser)) {
            return "Ваше сообщение: '%s'".formatted(messageFromUser);
        } else {
            throw new IllegalArgumentException("Message is not valid");
        }
    }

    /**
     * Метод, возвращающий {@code true}, если сообщение пользователя корректно.
     * Возвращает {@code false} если сообщение {@code null} или {@code ""}
     *
     * @param messageFromUser сообщение пользователя
     * @return {@code boolean} валидность сообщения
     */
    @Override
    public boolean isMessageValid(String messageFromUser) {
        return messageFromUser != null && !messageFromUser.isEmpty();
    }
}
