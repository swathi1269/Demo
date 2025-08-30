package allTests;

import org.testng.annotations.Test;

public class Login {
    @Test(groups = "smoke")
    public void HomeLoanLogin()
    {
        System.out.println("This method is for HomeLoanLogin");
    }

    @Test(groups = "smoke")
    public void CarLoanLogin()
    {
        System.out.println("This method is for CarLoanLogin");
    }

    @Test
    public void CreditLoanLogin()
    {
        System.out.println("This method is for CreditLoanLogin");
    }
    @Test(groups = "smoke")
    public void AppLoanLogin()
    {
        System.out.println("This method is for AppLoanLogin");
    }
}
