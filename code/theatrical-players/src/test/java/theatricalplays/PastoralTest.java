package theatricalplays;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PastoralTest {

    @Test
    void chargesOnlyTheBasePriceUpTo20Seats() {
        assertEquals(32000, new Pastoral().amountFor(20));
    }

    @Test
    void chargesExtraForEachSeatAbove20() {
        assertEquals(53000, new Pastoral().amountFor(55));
    }

    @Test
    void earnsExtraCreditForEveryTenSeats() {
        assertEquals(30, new Pastoral().volumeCredits(55));
    }
}
