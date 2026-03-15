package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LandingPage;
import pages.ReviewWriting;

public class TripAdvisorSteps {
    LandingPage landingPage=new LandingPage();
    ReviewWriting reviewWriting;

    @Given("User opens TripAdvisor site")
    public void user_opens_trip_advisor_site() {
        landingPage.openTripAdvisor();
    }
    @When("User search for {string}")
    public void user_search_for(String string) {
        landingPage.searchfield();
        reviewWriting=landingPage.switchtoiframe();
    }
    @When("User click on first option")
    public void user_click_on_first_option() {
        reviewWriting.clickfristele();
        reviewWriting.windowhandleing();

    }
    @When("Click write review")
    public void click_write_review() {
        reviewWriting.clickonreview();

    }
    @When("User select {int} star rating")
    public void user_select_star_rating(Integer int1) {
        reviewWriting.starhover();
    }
    @When("User enter the title and description")
    public void user_enter_the_title_and_description() {
        reviewWriting.titleandDes();
    }
    @Then("User select submit the review")
    public void user_select_submit_the_review() {
        reviewWriting.cntBtn();
    }


}
