package iscteiul.ista.blackbattleship.testsuite129827;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import static com.codeborne.selenide.WebDriverRunner.closeWebDriver;

public class SelenideTestBase {

    @BeforeEach
    public void setUp() {
        Configuration.browser = "firefox";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;
        Configuration.headless = false;
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}