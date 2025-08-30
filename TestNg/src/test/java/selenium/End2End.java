package selenium;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class End2End {
    @Test(dataProvider = "getData")
    public void WebsiteLogin(String username, String password) throws InterruptedException {
        String name = username;
        String pass = password;

        System.out.println(name);
        System.out.println(password);

    }

    @DataProvider
    public Object[][] getData() {
        Object[][] data = new Object[3][2];

        data[0][0] = "swathiacharya92@gmail.com";
        data[0][1] = "rahulshettyacademy";

        data[1][0] = "Bhuvaneshacharya92@gmail.com";
        data[1][1] = "rahulshettyacademy";

        data[2][0] = "Arjunacharya92@gmail.com";
        data[2][1] = "rahulshettyacademy";

        return data;
    }
}
