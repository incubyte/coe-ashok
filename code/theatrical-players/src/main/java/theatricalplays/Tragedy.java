package theatricalplays;

public class Tragedy implements PlayType {

    @Override
    public int amountFor(int audience) {
        var thisAmount = 40000;
        if (audience > 30) {
            thisAmount += 1000 * (audience - 30);
        }
        return thisAmount;
    }
}