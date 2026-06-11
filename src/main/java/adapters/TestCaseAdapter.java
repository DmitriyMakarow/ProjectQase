package adapters;

import io.restassured.module.jsv.JsonSchemaValidator;
import models.TestCaseRq;
import models.TestCaseRs;

import static io.restassured.RestAssured.given;

public class TestCaseAdapter extends BaseAdapter {

    public static TestCaseRs createTestCase(TestCaseRq testCaseRq) {
        return given()
                .spec(spec)
                .body(gson.toJson(testCaseRq))
                .log().all()
                .when()
                .post("/case/111")
                .then()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schema/testCaseSchema.json"))
                .log().all()
                .spec(ok200)
                .extract()
                .as(TestCaseRs.class);
    }
}
