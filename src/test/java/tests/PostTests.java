package tests;

import base.BaseTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PostTests extends BaseTest {

    @Test
    public void get_all_posts_test() {

        given()
                .when()
                .get("/posts")
                .then()
                .statusCode(200)
                .body("id", hasItems(1,2,3));
    }


    @Test
    public void get_single_post_test() {

        given()
                .when()
                .get("/posts/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("userId", equalTo(1));
    }


    @Test
    public void create_post_test() {

        String requestBody =
                "{\n" +
                        "  \"title\": \"Test Title\",\n" +
                        "  \"body\": \"Test Body\",\n" +
                        "  \"userId\": 1\n" +
                        "}";


        given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post("/posts")
                .then()
                .statusCode(201)
                .body("title", equalTo("Test Title"))
                .body("userId", equalTo(1));
    }

    @Test
    public void update_post_test() {

        String updatedBody =
                "{\n" +
                        "  \"id\": 1,\n" +
                        "  \"title\": \"Updated\",\n" +
                        "  \"body\": \"Updated body\",\n" +
                        "  \"userId\": 1\n" +
                        "}";


        given()
                .header("Content-Type", "application/json")
                .body(updatedBody)
                .when()
                .put("/posts/1")
                .then()
                .statusCode(200)
                .body("title", equalTo("Updated"));
    }

    @Test
    public void delete_post_test() {

        given()
                .when()
                .delete("/posts/1")
                .then()
                .statusCode(200);
    }

    @Test(dataProvider = "postData")
    public void get_multiple_posts(int id) {

        given()
                .when()
                .get("/posts/" + id)
                .then()
                .statusCode(200)
                .body("id", equalTo(id));
    }

    @DataProvider
    public Object[][] postData() {
        return new Object[][]{
                {1},
                {2},
                {3}
        };
    }

}


