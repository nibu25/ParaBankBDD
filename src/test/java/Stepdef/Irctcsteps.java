package Stepdef;

import Utils.ConfigReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Irctcsteps {
    String url = ConfigReader.getProperty("irctc");
    @Given("I open the IRCTC website")
    public void i_open_the_irctc_website() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
    @When("I search trains from {string} to {string}")
    public void i_search_trains_from_to(String string, String string2) {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
    @Then("I should be able to see list of trains")
    public void i_should_be_able_to_see_list_of_trains() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
    @Then("I save the first train details into JSON")
    public void i_save_the_first_train_details_into_json() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
}
