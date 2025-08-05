package cl.kibernum.pages
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage{
    private WebDriver driver;

    private By usernameField = By.id("username")
    private By passwordField = By.id("password")
    private By btnLogin = By.cssSelector("#loginForm > button");
    private By successMessage = By.cssSelector("#message > div");
    
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }
    

    public void enterUsername(String username){
    driver.findElement(usernameField).sendKeys(username);
}
public void enterPassword(String password){
    driver.findElement(passwordField).sendKeys(password);
}

    public void clickLogin() {
        driver.findElement(btnLogin).click();
    }

    public void getSuccessLoginMessage() {
        driver.findElement(successMessage).getText();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
}

}