package com.qa.practica6;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class Negativos_Test extends Base_Test {

    @Test
    public void testEmailInvalido() {
        driver.get("https://demoqa.com/text-box");
        
        WebElement emailField = driver.findElement(By.id("userEmail"));
        emailField.sendKeys("correo_sin_arroba");
        
        WebElement submitBtn = driver.findElement(By.id("submit"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", submitBtn);
        submitBtn.click();
        
        String classes = emailField.getAttribute("class");
        Assert.assertTrue(classes.contains("field-error"), "El campo de Email debería tener la clase CSS 'field-error'.");
    }

    @Test
    public void testRadioButtonNoDeshabilitado() {
        driver.get("https://demoqa.com/radio-button");
        
        WebElement noRadio = driver.findElement(By.id("noRadio"));
        // Following requirement: validate that it is NOT enabled
        Assert.assertFalse(noRadio.isEnabled(), "El radio button 'No' debería estar deshabilitado.");
    }

    @Test
    public void testWebTableVacia() {
        driver.get("https://demoqa.com/webtables");
        
        driver.findElement(By.id("addNewRecordButton")).click();
        
        WebElement submitModalBtn = driver.findElement(By.id("submit"));
        submitModalBtn.click();
        
        WebElement modal = driver.findElement(By.id("registration-form-modal"));
        Assert.assertTrue(modal.isDisplayed(), "El modal de registro debería permanecer abierto al enviar campos vacíos.");
    }

    @Test
    public void testFalloDobleClic() {
        driver.get("https://demoqa.com/buttons");
        
        WebElement doubleClickBtn = driver.findElement(By.id("doubleClickBtn"));
        doubleClickBtn.click(); // Simple click
        
        List<WebElement> messages = driver.findElements(By.id("doubleClickMessage"));
        Assert.assertEquals(messages.size(), 0, "El mensaje de doble clic no debería existir en el DOM tras un clic simple.");
    }
}
