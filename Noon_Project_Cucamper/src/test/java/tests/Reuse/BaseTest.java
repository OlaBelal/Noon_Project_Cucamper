//package tests.Reuse;
//
//import io.cucumber.java.After;
//import io.cucumber.java.Before;
//import org.testng.asserts.SoftAssert;
//
//public class BaseTest {
//    public SoftAssert softAssert;
//    public ConfigHandler configHandler;
//    public JsonFileManger jsonFileManger;
//    public ExcelFileManger excelFileManger;
//
//    @Before
//    public void setUp() {
//        configHandler = new ConfigHandler("src/main/resources/config.properties");
//        jsonFileManger = new JsonFileManger("src/main/resources/data.json");
//        excelFileManger = new ExcelFileManger("src/main/resources/sheet.xlsx", "Sheet1");
//        DriverSingleton.driverSingleton();
//        softAssert = new SoftAssert();
//    }
//
//    @After
//    public void tearDown() {
//        DriverSingleton.quitDriver();
//    }
//}