package data;

import org.testng.annotations.DataProvider;

public class TestData {

    @DataProvider(name = "loginData")
    public Object[][] getData() {
        return new Object[][]{
                {"student", "Password123"},
                {"wrong", "wrong"},
                {"", "Password123"},
                {"student", "",}
        };
    }
}