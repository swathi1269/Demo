package allTests;

import org.testng.annotations.Test;

public class RegressionTestPack {

    @Test(groups = {"Smoke","Sanity","Regression","Functional"})
    public void laodTheBrowser()
    {
        System.out.println("Launch the URL and load navigate to the URL ");
    }

    @Test(groups = {"Smoke","Sanity","Regression","Functional"})
    public  void Authenticate()
    {
        System.out.println("Enter username and password and click on login");
    }

    @Test(groups = {"Smoke","Sanity","Regression","Functional"})
    public void landingPageValidation()
    {
        System.out.println("Validate the Landing Page account validation");
    }

    @Test(groups = {"Regression"})
    public void createSavingAccount()
    {
        System.out.println("User should able to create Saving Accounts");
    }

    @Test(groups = {"Regression"},timeOut = 3000)
    public void createCurrentAccount()
    {
        System.out.println("User should able to create Current Accounts");
    }
    @Test(groups = {"Regression"},enabled =true)
    public void createDreamAccount()
    {
        System.out.println("User should able to create Dream Accounts");
    }

    @Test(groups = {"Regression"},enabled = false)
    public void createHatchAccount()
    {
        System.out.println("User should able to create Hatch Accounts");
    }

    @Test(groups = {"Regression"})
        public void createChildAccount()
    {
        System.out.println("User should able to create Child Accounts");
    }

    @Test(groups = {"Regression"}, dependsOnMethods = {"laodTheBrowser","Authenticate"})
    public void createShareDealingAccount()
    {
        System.out.println("User should able to create Share Drealing Accounts");
    }

    @Test(groups = {"Regression"},dependsOnMethods = {"createChildAccount","laodTheBrowser"})
    public void createCCAccount()
    {
        System.out.println("User should able to create Credit card Accounts");
    }

    @Test(groups = {"Regression","Functional"})
    public void OwnAccountTransfer()
    {
        System.out.println("User should able to transfer money within account");
    }

    @Test(groups = {"Functional","Regression"})
    public void DomesticMoneyTransfer()
    {
        System.out.println("User should able to transfer money within country");
    }

    @Test(groups = {"Functional","Regression"})
    public void InternationalMoneyTransfer()
    {
        System.out.println("User should able to transfer money outside the country");
    }

    @Test(groups = {"Functional"})
    public void updateUsername()
    {
        System.out.println("User should able to update the username");
    }

    @Test(groups = {"Functional"},dependsOnMethods = {"updateUsername","laodTheBrowser"})
    public void updatePassword()
    {
        System.out.println("User should able to update the Password");
    }

    @Test(groups = {"Functional"}, dependsOnMethods = {"OwnAccountTransfer","updateUsername","createChildAccount"})
    public void updatePhoneNumber()
    {
        System.out.println("User should able to update the PhoneNumber");
    }

    @Test(groups = {"Functional"},dependsOnMethods = {"laodTheBrowser","Authenticate","OwnAccountTransfer"})
    public void updateEmail()
    {
        System.out.println("User should able to update the Email");
    }

    @Test(groups = {"Sanity","Smoke","Regression","Functional"},dependsOnMethods = {"laodTheBrowser","Authenticate","landingPageValidation"})
    public void logout()
    {
        System.out.println("Logout");
    }
}
