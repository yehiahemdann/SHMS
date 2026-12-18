package gui.support;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/** Turning text from fields into values (with clear messages) and values back into text. */
public final class Formats {

    public static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    public static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm");
    public static final DateTimeFormatter DAY = DateTimeFormatter.ofPattern("EEE d MMM");

    private Formats() {
    }

    public static String date(LocalDate d) {
        return d == null ? "" : d.format(DATE);
    }

    public static String time(LocalTime t) {
        return t == null ? "" : t.format(TIME);
    }

    public static String dateTime(LocalDateTime d) {
        return d == null ? "" : d.format(DATE) + "  " + d.format(TIME);
    }

    public static String money(double amount) {
        return String.format("EGP %,.2f", amount);
    }

    public static LocalDate parseDate(String text, String field) {
        try {
            return LocalDate.parse(text.trim(), DATE);
        } catch (DateTimeParseException | NullPointerException e) {
            throw new IllegalArgumentException(field + " must be a date like 2026-12-19.");
        }
    }

    public static LocalDate parseOptionalDate(String text, String field) {
        return text == null || text.isBlank() ? null : parseDate(text, field);
    }

    public static LocalTime parseTime(String text, String field) {
        try {
            return LocalTime.parse(text.trim(), TIME);
        } catch (DateTimeParseException | NullPointerException e) {
            throw new IllegalArgumentException(field + " must be a time like 09:30.");
        }
    }

    public static double parseMoney(String text, String field) {
        if (text == null || text.isBlank()) {
            return 0;
        }
        try {
            return Double.parseDouble(text.trim().replace(",", ""));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(field + " must be a number.");
        }
    }

    public static int parseInt(String text, String field) {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException | NullPointerException e) {
            throw new IllegalArgumentException(field + " must be a whole number.");
        }
    }

    public static int age(LocalDate dob) {
        return dob == null ? -1 : java.time.Period.between(dob, LocalDate.now()).getYears();
    }
}
