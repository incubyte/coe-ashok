package theatricalplays;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class StatementCalculator {

    public Statement calculate(Invoice invoice, Map<String, Play> plays) {
        var totalAmount = 0;
        var totalCredits = 0;
        List<StatementLine> lines = new ArrayList<>();

        for (var perf : invoice.performances) {
            var play = plays.get(perf.playID);
            var playType = PlayTypes.of(play.type);
            var thisAmount = playType.amountFor(perf.audience);

            lines.add(new StatementLine(play.name, thisAmount, perf.audience));
            totalAmount += thisAmount;
            totalCredits += playType.volumeCredits(perf.audience);
        }

        return new Statement(invoice.customer, lines, totalAmount, totalCredits);
    }
}