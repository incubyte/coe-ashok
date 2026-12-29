package theatricalplays;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Map;

public class StatementPrinter {

    public String print(Invoice invoice, Map<String, Play> plays) {
        var statement = new StatementCalculator().calculate(invoice, plays);

        NumberFormat frmt = NumberFormat.getCurrencyInstance(Locale.US);

        var result = String.format("Statement for %s%n", statement.customerName());
        for (var line : statement.statementLines()) {
            result += String.format("  %s: %s (%s seats)%n", line.playName(), frmt.format(line.amount() / 100), line.audience());
        }
        result += String.format("Amount owed is %s%n", frmt.format(statement.totalAmount() / 100));
        result += String.format("You earned %s credits%n", statement.totalCredits());
        return result;
    }
}
