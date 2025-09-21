package co.edu.ufps;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;

public class MonthHelper {
    /**
     * Returns an array with the names in spanish of the last N months,
     * including the current month.
     * 
     * @param numberOfMonths number of months to go back.
     *                       Example: if it is 3 and the current month is March,
     *                       it will return {"enero", "febrero", "marzo"}.
     * @return an array of Strings with the month names in Spanish.
     */
    public static String[] getLastMonths(int numberOfMonths) {
        String[] months = new String[numberOfMonths];
        LocalDate today = LocalDate.now();

        for (int i = numberOfMonths - 1; i >= 0; i--) {
            LocalDate pastMonth = today.minusMonths(i);
            String monthName = pastMonth.getMonth()
                    .getDisplayName(TextStyle.FULL, Locale.forLanguageTag("es-ES"));

            months[numberOfMonths - 1 - i] = monthName;
        }

        return months;
    }
}
