package Lab_6.Exercise_1;

public class BrowserDemo {
    public static void main(String[] args) {

        BrowserHistory browser = new BrowserHistory();

        // Visit webpages and test back navigation
        browser.visit("google.com");
        browser.visit("youtube.com");
        browser.goBack();

        browser.visit("Facebook.com");
        browser.goBack();

        // Go forward once
        browser.goForward();

        // Visit a new webpage
        browser.visit("stackoverflow.com");

        // Display the current webpage
        browser.displayCurrentPage();

        // Display the complete browser history
        browser.displayHistory();
    }
}