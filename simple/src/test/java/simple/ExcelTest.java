package simple;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ExcelTest {
	@DataProvider(name = "excelData")
    public Object[][] getExcelData() throws Exception {
        return ExcelUtil.getData("TestData.xlsx", "Sheet1");
    }

    @Test(dataProvider = "excelData")
    public void loginTest(String username, String password) {
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
    }
}
