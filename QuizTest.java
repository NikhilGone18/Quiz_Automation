package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class QuizTest {

    public static void main(String[] args) {

        // ---------- Chrome setup (NO manual chromedriver needed) ----------
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");

        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            // ---------- Open quiz HTML ----------
            String url = "file:///Users/nikhilgone/Desktop/quiz/index.html";
            driver.get(url);

            // ---------- Verify landing page ----------
            System.out.println("URL: " + driver.getCurrentUrl());
            System.out.println("Title: " + driver.getTitle());

            // ---------- Click Start button ----------
            WebElement startBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("startBtn"))
            );
            startBtn.click();

            // ---------- Answer all questions ----------
            while (true) {
                try {
                    // Select first available option
                    WebElement option = wait.until(
                            ExpectedConditions.elementToBeClickable(
                                    By.cssSelector("#options button")
                            )
                    );
                    option.click();

                    sleep(500);

                    // Click Next
                    WebElement nextBtn = driver.findElement(By.id("nextBtn"));
                    nextBtn.click();

                    sleep(500);

                } catch (Exception e) {
                    // No more questions
                    break;
                }
            }

            // ---------- Verify result page ----------
            WebElement score = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("scoreText"))
            );
            System.out.println("Final Result: " + score.getText());

        } finally {
            // ---------- Close browser ----------
            driver.quit();
        }
    }

    // ---------- Safe sleep method ----------
    private static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

