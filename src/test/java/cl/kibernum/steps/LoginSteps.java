package cl.kibernum.steps

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import cl.kibernum.pages.LoginPage;
import io.cucumber.java.*;

public class LoginSteps{
    private WebDriver driver;
    private LoginPage loginPage;

    

@Before
 public void setUp(){
    ChromeOptions options = new ChromeOptions();
    //options.addArguments("--headless");
    driver = new ChromeDriver(options);
 }
 

    @After
    public void tearDown() {
        if(driver != null) {
            driver.quit();
        }
    }

    @Given("que el usuario está en la página de login")
    public void que_el_usuario_esta_en_la_pagina_de_login(){
        driver.get("https://admin-login-selenium.netlify.app/");
        loginPage = new LoginPage(driver);
        tomarSnapshot("tomar_login_page");
        
    }

    @When("ingresa usuario {string} y clave {usuario}") 
    public void ingresa_usuario_y_clave(String usuario, String clave){
        loginPage.login(usuario, clave);
    }

    @Then("debería ver el mensaje {string}")
    public void ingresa_usuario_y_clave(String message){
        loginPage.getSuccessLoginMessage();
    }
    // Toma snapshot
    private void tomarSnapshot(String nombre) {
        try {
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Files.createDirectories(Paths.get("target/screenshots"));
        String fileName = "target/screenshots/" + nombre + ".png";
        Files.copy(screenshot.toPath(), Paths.get(fileName), java.nio.file.StandardCopyOption.REPLACE_EXISTING);

        } catch(IOException e) {
        e.printStackTrace();
        throw new RuntimeException("Error al tomar snapshot: " + e.getMessage());
        }
    }

}