package Utils;

import org.testng.annotations.DataProvider;

public class MyDataProviders {

    //---Valid Search City Data--//
    @DataProvider(name = "cityData")
    public Object[][] getCities() {
        return new Object[][] {
                {"Mumbai"},
                {"Lucknow"}
        };
    }

    //---Valid Search City Data--//
    @DataProvider(name = "InvalidCityData")
    public Object[][] getInvalidCities() {
        return new Object[][] {
                {"xyz"},
                {"xyz123"},
                {"xyz123!"},
                {"123!"}
        };
    }

    //---Valid Signin data--//
    @DataProvider(name = "validCredentials")
    public Object[][] getValidSigninData(){
        return new Object[][]{
                {"israr.ahmad@gmail.com","Yspl2009@",true},
                {"israr.ahmad@gmail.com","Yspl2009@",false}
        };
    }
    //---Invalid Signin data--//
    @DataProvider(name = "invalidCredentials")
    public Object[][] provideInvalidCredentials() {
        return new Object[][] {
                {"", "",true},                              // Empty username and password
                {"validUser", "",false},                   // Empty password
                {"", "validPass",true},                     // Empty username
                {"invalidUser", "invalidPass",false},       // Completely wrong credentials
                {"validUser", "wrongPass",true},             // Valid username, wrong password
                {"<script>", "123456",false},               // Injection attempt
                {"admin';--", "admin123",true},             // SQL injection pattern
                {"user@example.com", " ",false},         // Password with only space
                {"   ", "password123",true}            // Username with only spaces

        };
    }

    //---Weather Layer Names--//
    @DataProvider(name = "layerData")
    public Object[][] getLayerName(){
        return new Object[][]{
                {"Temperature"},
                {"Pressure"},
                {"Wind speed"},
                {" Clouds"},
                {" Global Precipitation"}
        };
    }

    @DataProvider(name = "ExcelloginData")
    public Object[][] getData() {
        String filePath = "src/test/java/testData.xlsx";
        return ExcelUtils.readExcelData(filePath, "Sheet1");

    }
}
