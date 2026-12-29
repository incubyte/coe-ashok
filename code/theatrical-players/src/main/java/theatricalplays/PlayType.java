package theatricalplays;

public interface PlayType {

    int amountFor(int audience);

    default int volumeCredits(int audience) {
        return Math.max(audience-30,0);
    }
}
