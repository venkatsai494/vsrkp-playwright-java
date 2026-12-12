package practise;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class FirstScript {
    public static void main(String[] args) {
        Playwright pw = Playwright.create(); // Creates and initializes the Playwright instance
        Browser b = pw.chromium().launch(// Launches a Chromium browser
                new BrowserType.LaunchOptions().setHeadless(false));// Opens browser in visible mode
        Page p = b.newPage(); // Creates a new isolated browser context and page
        p.navigate("http://www.google.com");
        System.out.println("Page Title: " + p.title());
        p.type("//textarea[@aria-label='Search']", "Venkat Sai Parpelli");
        p.click("(//input[@name='btnK'])[last()]");
        b.close();// Closes the browser and all associated pages and contexts
        p.close();// Disposes of the Playwright instance and its resources
    }
}
