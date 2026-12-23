package ir.lifeplan
import org.junit.Assert.assertEquals
import org.junit.Test
class DomainTest {
    @Test fun emptyListHasZeroProgress() { assertEquals(0, completionPercent(0, 0)) }
    @Test fun halfDoneIsFiftyPercent() { assertEquals(50, completionPercent(1, 2)) }
    @Test fun progressIsCapped() { assertEquals(100, completionPercent(5, 2)) }
}
