package allTests;

import org.testng.annotations.Test;

public class Loan {
    @Test(groups = "smoke")
    public void HomeLoan()
    {
        System.out.println("This method is for Home Loan");
    }

    @Test
    public void CarLoan()
    {
        System.out.println("This method is for Car Loan");
    }

    @Test(groups = "smoke")
    public void CreditLoan()
    {
        System.out.println("This method is for Credit Loan");
    }
    @Test
    public void AppLoan()
    {
        System.out.println("This method is for Application Loan");
    }
}
