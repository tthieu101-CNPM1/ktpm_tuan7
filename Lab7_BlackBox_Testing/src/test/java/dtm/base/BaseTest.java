package dtm.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

public abstract class BaseTest {

    // Khai báo ThreadLocal<WebDriver> để hỗ trợ parallel execution
    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    @BeforeMethod
    public void setUp(Method method) {
        // Khởi tạo ChromeDriver qua WebDriverManager
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driverThreadLocal.set(driver);

        // Maximize window, set implicit wait 10s
        getDriver().manage().window().maximize();
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Ghi log tên test đang chạy
        System.out.println("Đang chạy test: " + method.getName());
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        // Nếu result là FAILURE chụp screenshot lưu vào /screenshots/
        if (ITestResult.FAILURE == result.getStatus()) {
            try {
                TakesScreenshot ts = (TakesScreenshot) getDriver();
                File source = ts.getScreenshotAs(OutputType.FILE);
                File target = new File("./screenshots/" + result.getName() + ".png");
                target.getParentFile().mkdirs();
                Files.copy(source.toPath(), target.toPath(), StandardCopyOption.REPLACE_EXISTING);
                System.out.println("Đã chụp screenshot lỗi: " + target.getAbsolutePath());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        // Đóng driver, remove ThreadLocal
        if (getDriver() != null) {
            getDriver().quit();
            driverThreadLocal.remove();
        }
    }

    public WebDriver getDriver() {
        // Trả về driver của thread hiện tại
        return driverThreadLocal.get();
    }
}