package org.prog.session12;

import com.jayway.jsonpath.JsonPath;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.hasLength;

public class RestAssured1 {
    @Test
    public void TestRequest(){
        RequestSpecification request = RestAssured.given();
        request.baseUri("https://randomuser.me/");//adress of host
        request.basePath("/api");// путь
       //  request.header(); хедеры
      //  request.body("...");// тело запроса
        request.queryParam("inc",
                "gender,name,nat,location,login");
        request.queryParam("results", 3 );
        request.accept("application/json");// какой ожидаю ответ(в каком формате)
        request.get();

        Response response = request.get();

        ValidatableResponse validatableResponse = response.then();
        validatableResponse.body("results", Matchers.hasSize(3));
        validatableResponse.body("results[*].name.title",
                Matchers.hasItem("Mr"));
       validatableResponse.body("results[*].location.street", Matchers.notNullValue());
        System.out.println("street value not null");
       validatableResponse.body("results[*].location.number", Matchers.notNullValue());
        System.out.println("number value not null");
        validatableResponse.body("results[*].login.sha256", everyItem(hasLength(64)));
        System.out.println("sha256 has lenght 64");
        response.prettyPrint();

    }
}
