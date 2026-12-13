
package booking;

import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class JourneyDateService {

    public static Date parse(String input) {

        try {
            DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("uuuu-MM-dd")
                    .withResolverStyle(ResolverStyle.STRICT);

            LocalDate journeyDate =
                LocalDate.parse(input.trim(), formatter);

            // Check whether the date is in the past
            if (journeyDate.isBefore(LocalDate.now())) {
                System.out.println(
                    "Journey date cannot be in the past. Please try again."
                );
                return null;
            }

            return Date.valueOf(journeyDate);

        } catch (DateTimeParseException | NullPointerException e) {

            System.out.println(
                "Invalid date! Please enter date in YYYY-MM-DD format."
            );

            return null;
        }
    }
}
