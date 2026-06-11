package tests.api;

import adapters.ProjectAdapter;
import models.ProjectRq;
import models.ProjectRs;
import org.testng.annotations.Test;

import static adapters.ProjectAdapter.createProject;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class ProjectAPITest {

    ProjectRq rq = ProjectRq.builder()
            .title("New API Test 3")
            .code("333")
            .description("test")
            .access("all")
            .group("test")
            .build();

    @Test
    public void checkCreateProject() {
        ProjectRs rs = createProject(rq);
        ProjectAdapter.getProject("333");
        assertTrue(rs.status);
        assertEquals(rs.result.code, "333");
        ProjectAdapter.deleteProject("333");
    }
}
