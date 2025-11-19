package com.stepDefinitionTestNG;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import com.setup.BaseSteps;

public class Hooks {

    @Before
    public void setUp() {
        BaseSteps.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");; // Initializes driver if null
    }

    @After
    public void tearDown() throws InterruptedException {
    	Thread.sleep(3000);
        BaseSteps.quitDriver(); // Closes driver after scenario
    }
}
