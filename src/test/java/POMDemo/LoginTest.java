package POMDemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {

    public static void main(String[] args) {

        ChromeDriver driver = new ChromeDriver();


        LoginPage2 pg = new LoginPage2(driver);

        driver.get("https://www.saucedemo.com/");

        pg.enterUsername("standard_user");

        pg.enterPassword("secret_sauce");

        pg.clickButton();

    }
}
