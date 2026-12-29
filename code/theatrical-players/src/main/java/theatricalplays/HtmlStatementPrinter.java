package theatricalplays;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Map;

public class HtmlStatementPrinter {

    public String print(Invoice invoice, Map<String, Play> plays) {
        var statement = new StatementCalculator().calculate(invoice, plays);

        NumberFormat frmt = NumberFormat.getCurrencyInstance(Locale.US);

        var result = String.format("<h1>Statement for %s</h1>%n", statement.customerName());
        result += String.format("<table>%n");
        result += String.format("  <tr><th>Play</th><th>Seats</th><th>Cost</th></tr>%n");
        for (var line : statement.statementLines()) {
            result += String.format("  <tr><td>%s</td><td>%s</td><td>%s</td></tr>%n",
                    line.playName(), line.audience(), frmt.format(line.amount() / 100));
        }
        result += String.format("</table>%n");
        result += String.format("<p>Amount owed is %s</p>%n", frmt.format(statement.totalAmount() / 100));
        result += String.format("<p>You earned %s credits</p>%n", statement.totalCredits());
        return result;
    }
}