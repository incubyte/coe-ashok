package theatricalplays;

public class History implements PlayType {
    @Override
    public int amountFor(int audience) {
        var thisAmount = 35000;
        if (audience > 25) {
            thisAmount += 800 * (audience - 25);
        }
        return thisAmount;
    }

}