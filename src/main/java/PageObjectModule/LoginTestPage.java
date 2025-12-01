package PageObjectModule;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class LoginTestPage {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        SwagLabLoginPage login=new SwagLabLoginPage(driver);
        login.inputSwagusename("standard_user");
        login.inputSwagPass("secret_sauce" );
        login.Login();

        SwagLabHomePage pages=new SwagLabHomePage(driver) ;
        String actlogo = pages.ImgLogo();
        String explogo="Swag Labs";

                if(actlogo.equalsIgnoreCase(explogo))
                {
                    System.out.println("tc is pass");
                }
                else {
                    System.out.println("tc is fail");
                }



    }
}
