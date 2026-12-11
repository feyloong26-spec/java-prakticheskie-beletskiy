package ru.beletskiy.zorina.pr02.dates;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.Locale;

final class DateInput {
    static final DateTimeFormatter MINUTE = DateTimeFormatter.ofPattern(
            "dd.MM.uuuu HH:mm", Locale.forLanguageTag("ru-RU")).withResolverStyle(ResolverStyle.STRICT);
    static final DateTimeFormatter SECOND = DateTimeFormatter.ofPattern(
            "dd.MM.uuuu HH:mm:ss", Locale.forLanguageTag("ru-RU"));

    private DateInput() {}

    static LocalDateTime parse(String value) {
        return LocalDateTime.parse(value.strip(), MINUTE);
    }
}
