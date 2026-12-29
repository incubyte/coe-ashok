package theatricalplays;

public class Pastoral implements PlayType {

    @Override
    public int amountFor(int audience) {
        var thisAmount = 32000;
        if (audience > 20) {
            thisAmount += 600 * (audience - 20);
        }
        return thisAmount;
    }

    @Override
    public int volumeCredits(int audience) {
        return PlayType.super.volumeCredits(audience) + audience / 10;
    }
}
