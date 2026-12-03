package Demo;
import POJO.GetCourses;
import POJO.Mobile;
import POJO.webAutomation;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.*;

public class GetCourseDetails {
    public static void main(String[] args) {

        String[] courseTitles = {"Selenium Webdriver Java","Cypress","Protractor"};

        String response=given().formParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
                .formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
                .formParam("grant_type", "client_credentials")
                .formParam("scope", "trust")
                .when().log().all()
                .post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token").asString();
        System.out.println(response);

        JsonPath js=new JsonPath(response);
       String access_token= js.getString("access_token");


       GetCourses gs=given().queryParam("access_token",access_token)
               .when().log().all()
               .get("https://rahulshettyacademy.com/oauthapi/getCourseDetails")
               .as(GetCourses.class);

       //System.out.println(gs);

        System.out.println(gs.getLinkedIn());
        System.out.println(gs.getInstructor());
        //System.out.println(gs.getCourses().getMobile().get(1).getCourseTitle());

        List<Mobile> mobCourse=gs.getCourses().getMobile();
        for(int i=0;i<mobCourse.size();i++)
        {
            if(mobCourse.get(i).getCourseTitle().equalsIgnoreCase("Appium-Mobile Automation using Java"))
            {
               System.out.println( mobCourse.get(i).getPrice());
            }
        }
        ArrayList<String> webActualList=new ArrayList<>();
        List<webAutomation> webCourseTitles = gs.getCourses().getWebAutomation();
        for(int j=0;j<webCourseTitles.size();j++)
        {
           // String webCourseTitle= webCourseTitles.get(j).getCourseTitle();
            //System.out.println(webCourseTitles);
            webActualList.add(webCourseTitles.get(j).getCourseTitle());
        }

        List<String> WebExpList= Arrays.asList(courseTitles);
        Assert.assertEquals(WebExpList, webActualList);



    }
}
