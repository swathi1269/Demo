package allTests;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class HomeLoan {
    @Test(groups = "smoke")
    public void PersonalLoanLogin()
    {
        System.out.println("This method is for Personal loan Login");
    }

    @Test(groups = "sanity")
    public void PersonalLoanLandingPage()
    {
        System.out.println("This method is for Personal loan Landing Page");
    }

    @Test(groups = "smoke")
    public void PersonalLoanLogout()
    {
        System.out.println("This method is for Personal loan Log Out");
    }

    @BeforeTest
    public void startup()
    {
        System.out.println("This method is to start the browser");
    }

    @AfterTest
    public void teardown()
    {
        System.out.println("This method is close browser");
    }
}
