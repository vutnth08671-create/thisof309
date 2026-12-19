public class PasswordValidator {

    public static boolean isValid(String password) {
        if (password == null) {
            throw new IllegalArgumentException("Mật khẩu không được null");
        }
        if (password.length() < 8 || password.length() > 20) {
            return false;
        }
        boolean coChuHoa = false;
        boolean coChuSo = false;
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                coChuHoa = true;
            }
            if (Character.isDigit(c)) {
                coChuSo = true;
            }
        }
        return coChuHoa && coChuSo;
    }
}
