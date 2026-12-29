

package theatricalplays;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HistoryTest {

    @Test
    void chargesOnlyTheBasePriceUpTo25Seats() {
        assertEquals(35000, new History().amountFor(25));
    }

    @Test
    void chargesExtraForEachSeatAbove25() {
        assertEquals(57400, new History().amountFor(53));
    }

    @Test
    void earnsOneCreditForEachSeatAbove30() {
        assertEquals(23, new History().volumeCredits(53));
    }
}