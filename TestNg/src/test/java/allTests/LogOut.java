package allTests;

import org.testng.annotations.Test;

public class LogOut {
    @Test
    public void HomeLoanLogOut()
    {
        System.out.println("This method is for HomeLoanLogOut");
    }

    @Test(groups = "smoke")
    public void CarLoanLogOut()
    {
        System.out.println("This method is for CarLoanLogOut");
    }

    @Test
    public void CreditLoanLogOut()
    {
        System.out.println("This method is for CreditLoanLogOut");
    }
    @Test(groups = "smoke")
    public void AppLoanLogOut()
    {
        System.out.println("This method is for AppLoanLogOut");
    }
}
