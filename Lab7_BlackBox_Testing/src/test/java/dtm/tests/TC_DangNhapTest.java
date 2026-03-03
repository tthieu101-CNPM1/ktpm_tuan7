package dtm.tests;

import dtm.base.BaseTest;
import dtm.data.DangNhapData;
import dtm.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_DangNhapTest extends BaseTest {

    @Test(
            dataProvider = "du_lieu_dang_nhap",
            dataProviderClass = DangNhapData.class,
            description = "Kiểm thử đăng nhập với nhiều bộ dữ liệu"
    )
    public void kiemThuDangNhap(String username, String password, String ketQuaMongDoi, String moTa) {
        getDriver().get("https://www.saucedemo.com");
        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.dangNhap(username, password);

        switch (ketQuaMongDoi) {
            case "THÀNH CÔNG":
                Assert.assertTrue(loginPage.isDangTrangSanPham(), moTa + ": Đăng nhập không thành công, chưa chuyển sang trang sản phẩm.");
                break;
            case "BỊ KHÓA":
                String loiBiKhoa = loginPage.layThongBaoLoi();
                Assert.assertNotNull(loiBiKhoa, moTa + ": Không hiển thị thông báo lỗi.");
                Assert.assertTrue(loiBiKhoa.contains("locked out"), moTa + ": Thông báo lỗi không đúng.");
                break;
            case "SAI THÔNG TIN":
                String loiSaiThongTin = loginPage.layThongBaoLoi();
                Assert.assertNotNull(loiSaiThongTin, moTa + ": Không hiển thị thông báo lỗi.");
                Assert.assertTrue(loiSaiThongTin.contains("do not match"), moTa + ": Thông báo lỗi không đúng.");
                break;
            case "TRƯỜNG TRỐNG":
                String loiTruongTrong = loginPage.layThongBaoLoi();
                Assert.assertNotNull(loiTruongTrong, moTa + ": Không hiển thị thông báo lỗi.");
                Assert.assertTrue(loiTruongTrong.contains("is required"), moTa + ": Thông báo lỗi không đúng.");
                break;
            default:
                Assert.fail("Kết quả mong đợi không xác định: " + ketQuaMongDoi);
        }
    }
}