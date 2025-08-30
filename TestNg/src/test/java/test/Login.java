package test;

import org.testng.annotations.Test;

public class Login {
    @Test
    public void mobileLogin()
    {
        System.out.println("Login using mobile ");
    }

    @Test
    public void browser()
    {
        System.out.println("Login using browser ");
    }

    @Test
    public void appLogin()
    {
        System.out.println("Login using application ");
    }

    @Test
    public void usingAPI()
    {
        System.out.println("Login using API ");
    }
}
