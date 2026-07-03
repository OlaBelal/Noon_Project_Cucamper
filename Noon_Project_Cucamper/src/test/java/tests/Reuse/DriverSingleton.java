//package tests.Reuse;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//
//public class DriverSingleton {
//    private static DriverSingleton  driverSingleton=null;
//    private static WebDriver driver;
//    private DriverSingleton(){
//        setDriver();
//    }
//    public static DriverSingleton driverSingleton(){
//        if(driverSingleton==null){
//            driverSingleton= new DriverSingleton();
//        }
//        return  driverSingleton;
//    }
//    private  void  setDriver(){
//        ChromeOptions chromeOptions = new ChromeOptions();
//        chromeOptions.addArguments("--incognito");
//        driver = new ChromeDriver(chromeOptions);
//        driver.manage().window().maximize();
//    }
//    public static void quitDriver() {
//        if (driver != null) {
//            driver.quit();
//            driver = null;
//        }
//        driverSingleton = null;
//    }
//    public  WebDriver getDriver(){
//        return driver;
//    }
//}
