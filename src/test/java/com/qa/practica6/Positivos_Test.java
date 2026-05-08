package com.qa.practica6;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Positivos_Test extends Base_Test {

    @Test
    public void testLlenadoTextBox() {
        driver.get("https://demoqa.com/text-box");
        
        driver.findElement(By.id("userName")).sendKeys("Juan Perez");
        driver.findElement(By.id("userEmail")).sendKeys("juan.perez@example.com");
        driver.findElement(By.id("currentAddress")).sendKeys("Calle Falsa 123, Ciudad");
        
        WebElement submitBtn = driver.findElement(By.id("submit"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", submitBtn);
        submitBtn.click();
        
        WebElement output = driver.findElement(By.id("output"));
        Assert.assertTrue(output.isDisplayed(), "El contenedor de salida (id='output') no es visible.");
    }

    @Test
    public void testRadioButtonYes() {
        driver.get("https://demoqa.com/radio-button");
        
        // Click on the label of the 'Yes' radio button
        driver.findElement(By.xpath("//label[@for='ts-1']")).click();
        
        WebElement successText = driver.findElement(By.className("text-success"));
        Assert.assertEquals(successText.getText(), "Yes", "El texto de éxito no es 'Yes'.");
    }

    @Test
    public void testDobleClic() {
        driver.get("https://demoqa.com/buttons");
        
        WebElement doubleClickBtn = driver.findElement(By.id("doubleClickBtn"));
        Actions actions = new Actions(driver);
        actions.doubleClick(doubleClickBtn).perform();
        
        WebElement message = driver.findElement(By.id("doubleClickMessage"));
        Assert.assertTrue(message.isDisplayed(), "El mensaje de doble clic no apareció.");
    }

    @Test
    public void testCheckboxHome() {
        driver.get("https://demoqa.com/checkbox");
        
        // DemoQA checkboxes are often wrapped in labels/divs
        WebElement homeCheckbox = driver.findElement(By.xpath("//label[contains(text(), 'Home')]"));
        homeCheckbox.click();
        
        WebElement result = driver.findElement(By.id("result"));
        Assert.assertTrue(result.isDisplayed(), "El contenedor de resultado no es visible.");
    }
}
