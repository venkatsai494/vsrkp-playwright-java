package practise;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class FirstScript {
    public static void main(String[] args) {
        Playwright pw = Playwright.create();
        Browser b = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page p = b.newPage();
        p.navigate("http://www.google.com");
        System.out.println("Page Title: " + p.title());
        p.type("//textarea[@aria-label='Search']", "Venkat Sai Parpelli");
        p.click("(//input[@name='btnK'])[last()]");
        b.close();
        p.close();
    }
}
