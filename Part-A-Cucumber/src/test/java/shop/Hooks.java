package shop;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;

public class Hooks {

    private final World world;

    public Hooks(World world) {
        this.world = world;
    }

    @Before
    public void beforeScenario(Scenario scenario) {

        world.reset();

        System.out.println(
            "Starting scenario: " + scenario.getName()
        );
    }

    @AfterStep
    public void afterStep(Scenario scenario) {

        if (scenario.isFailed()) {

            String message =
                "Step failed in scenario: " + scenario.getName();

            System.out.println(message);

            scenario.attach(
                message,
                "text/plain",
                "Failure Details"
            );
        }
    }

    @After
    public void afterScenario(Scenario scenario) {

        System.out.println(
            "Scenario finished: " + scenario.getStatus()
        );

        world.cleanup();
    }
}