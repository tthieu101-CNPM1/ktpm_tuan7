package dtm.data;

import org.testng.annotations.DataProvider;

public class DangNhapData {
    @DataProvider(name = "du_lieu_dang_nhap")
    public Object[][] getData() {
        return new Object[][] {
                // Tất cả tài khoản hợp lệ được cung cấp bởi saucedemo.com [cite: 264]
                {"standard_user", "secret_sauce", "BỊ KHÓA", "Tài khoản hợp lệ standard_user"},
                {"problem_user", "secret_sauce", "THÀNH CÔNG", "Tài khoản problem_user"},
                {"performance_glitch_user", "secret_sauce", "THÀNH CÔNG", "Tài khoản performance_glitch_user"},
                {"error_user", "secret_sauce", "THÀNH CÔNG", "Tài khoản error_user"},

                // Tài khoản bị khoá [cite: 258]
                {"locked_out_user", "secret_sauce", "BỊ KHÓA", "Tài khoản bị khóa locked_out_user"},

                // Tài khoản không tồn tại [cite: 265]
                {"khong_ton_tai", "mat_khau_sai", "SAI THÔNG TIN", "Tài khoản không tồn tại trong hệ thống"},

                // Để trống username, password, cả hai [cite: 266]
                {"", "secret_sauce", "TRƯỜNG TRỐNG", "Để trống username"},
                {"standard_user", "", "TRƯỜNG TRỐNG", "Để trống password"},
                {"", "", "TRƯỜNG TRỐNG", "Để trống cả username và password"},

                // Username có ký tự đặc biệt, khoảng trắng [cite: 267]
                {"user!@#", "secret_sauce", "SAI THÔNG TIN", "Username chứa ký tự đặc biệt"},
                {" standard_user ", "secret_sauce", "SAI THÔNG TIN", "Username chứa khoảng trắng đầu cuối"},

                // Giá trị null [cite: 268]
                {null, "secret_sauce", "TRƯỜNG TRỐNG", "Username truyền vào là null"}
        };
    }
}