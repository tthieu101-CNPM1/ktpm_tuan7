package dtm.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    private WebDriver driver;

    @FindBy(id = "user-name")
    private WebElement userNameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(css = "div[data-test='error']")
    private WebElement errorMessage;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void nhapUsername(String username) {
        if (username != null) {
            userNameField.clear();
            userNameField.sendKeys(username);
        }
    }

    public void nhapPassword(String password) {
        if (password != null) {
            passwordField.clear();
            passwordField.sendKeys(password);
        }
    }

    public void clickDangNhap() {
        loginButton.click();
    }

    /** Thực hiện đăng nhập đầy đủ */
    public void dangNhap(String user, String pass) {
        nhapUsername(user);
        nhapPassword(pass);
        clickDangNhap();
    }

    /** Trả về nội dung thông báo lỗi, null nếu không có lỗi */
    public String layThongBaoLoi() {
        try {
            return errorMessage.getText();
        } catch (Exception e) {
            return null;
        }
    }

    /** Kiểm tra đã chuyển sang trang inventory chưa */
    public boolean isDangTrangSanPham() {
        return driver.getCurrentUrl().contains("inventory.html");
    }
}