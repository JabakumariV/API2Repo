package Demo;

import POJO.AddPLace;
import POJO.Location;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.*;
import java.util.ArrayList;
import java.util.List;

import static io.restassured.path.json.JsonPath.given;

public class getPlaceDetails {

    public static void main(String[] args) {

        RestAssured.baseURI="https://rahulshettyacademy.com";
        AddPLace p =new AddPLace();
        p.setAccuracy(50);
        p.setAddress("29, side layout, cohen 09");
        p.setLanguage("French-IN");
        p.setPhone_number("(+91) 983 893 3937");
        p.setWebsite("https://rahulshettyacademy.com");
        p.setName("Frontline house");

        List<String> myList =new ArrayList<String>();
        myList.add("shoe park");
        myList.add("shop");
        p.setTypes(myList);

        Location l =new Location();
        l.setLat(-38.383494);
        l.setLang(33.427362);
        p.setLocation(l);

        String response=given().log().all().queryParam("key", "qaclick123")
                .body(p)
                .when().post("/maps/api/place/add/json")
                .then().log().all()
        .assertThat().statusCode(200).extract().response().asString();

        //JsonPath js=new JsonPath(response);
      System.out.print("Response"+response);
    }
}
