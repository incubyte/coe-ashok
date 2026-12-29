package theatricalplays;

import java.util.List;

public record Statement(String customerName, List<StatementLine> statementLines, int totalAmount, int totalCredits) {
}