package theatricalplays;

public class Comedy implements PlayType {
    @Override
    public int amountFor(int audience) {
        var thisAmount = 30000;
        if (audience > 20) {
            thisAmount += 10000 + 500 * (audience - 20);
        }
        thisAmount += 300 * audience;
        return thisAmount;


    }

    @Override
    public int volumeCredits(int audience) {
        return PlayType.super.volumeCredits(audience) + audience / 5;
    }
}
