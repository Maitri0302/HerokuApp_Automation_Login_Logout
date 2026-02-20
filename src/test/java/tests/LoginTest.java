package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;


public class LoginTest extends BaseTest {

    //Valid test case with right username and right password
    @Test(groups = {"smoke", "regression"}, priority = 1)
    public void testValidLogin_001(){
        LoginPage lp = new LoginPage(driver);
        lp.login("tomsmith", "SuperSecretPassword!");
        String msg = lp.getFlashMessage();
        Assert.assertTrue(msg.contains("You logged into a secure area!"));
        System.out.println("Valid login test_1 passed!");
    }
    //Invalid test case with wrong username and wrong password
    @Test(groups = {"regression"}, priority = 2)
    public void testInvalidLogin_002(){
        LoginPage lp = new LoginPage(driver);
        lp.login("Hello","hello");
        String msg = lp.getFlashMessage();
        Assert.assertTrue(msg.contains("Your username is invalid!"));
        System.out.println("Invalid Login test_2 passed!");
    }
    //Invalid test case with wrong username and right password
    @Test(groups = {"regression"}, priority = 3)
    public void testInvalidLogin_003(){
        LoginPage lp = new LoginPage(driver);
        lp.login("Hello","SuperSecretPassword!");
        String msg = lp.getFlashMessage();
        Assert.assertTrue(msg.contains("Your username is invalid!"));
        System.out.println("Invalid Login test_3 passed!");
    }
    //Invalid test case with right username and wrong password
    @Test(groups = {"regression"}, priority = 4)
    public void testInvalidLogin_004() {
        LoginPage lp = new LoginPage(driver);
        lp.login("tomsmith", "hello11");
        String msg = lp.getFlashMessage();
        Assert.assertTrue(msg.contains("Your password is invalid!"));
        System.out.println("Invalid Login test_4 passed!");
    }
    //Logout with valid username and password
    @Test(groups = {"smoke", "regression"}, priority = 5)
    public void testValidLogout_005(){
        LoginPage lp = new LoginPage(driver);
        lp.login("tomsmith", "SuperSecretPassword!");
        Assert.assertTrue(lp.getFlashMessage().contains("You logged into a secure area!"));
        lp.clickLogout();
        Assert.assertTrue(lp.getFlashMessage().contains("You logged out of the secure area!"));
        System.out.println("Valid Logout test_5 passed!");
    }
}
