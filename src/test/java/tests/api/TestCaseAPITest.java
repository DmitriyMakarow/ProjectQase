package tests.api;

import models.TestCaseRq;
import models.TestCaseRs;
import org.testng.annotations.Test;

import static adapters.TestCaseAdapter.createTestCase;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertTrue;

public class TestCaseAPITest {

    TestCaseRq rq = TestCaseRq.builder()
            .stepsType("classic")
            .description("test")
            .preconditions("test")
            .postconditions("test")
            .title("checkCreateTestCaseAPI7")
            .severity(1)
            .priority(2)
            .behavior(3)
            .type(4)
            .layer(2)
            .isFlaky(0)
            .automation(1)
            .isManual(0)
            .isToBeAutomated(0)
            .status(1)
            .createdAt("2026-06-11")
            .updatedAt("2026-06-11")
            .build();

    @Test
    public void checkCreateTestCase() {
        TestCaseRs rs = createTestCase(rq);
        assertTrue(rs.status);
        assertNotNull(rs.result.id);
    }
}
