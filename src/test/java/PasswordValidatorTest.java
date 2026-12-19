import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordValidatorTest {

    @Test
    void matKhauNull_nemIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> PasswordValidator.isValid(null));
    }

    @Test
    void matKhauRong_traVeFalse() {
        assertFalse(PasswordValidator.isValid(""));
    }

    @Test
    void doDai7_duoiBienDuoi_traVeFalse() {
        assertFalse(PasswordValidator.isValid("Abc1234"));
    }

    @Test
    void doDai8_bienDuoi_traVeTrue() {
        assertTrue(PasswordValidator.isValid("Abc12345"));
    }

    @Test
    void doDai9_trenBienDuoi_traVeTrue() {
        assertTrue(PasswordValidator.isValid("Abc123456"));
    }

    @Test
    void doDai14_giuaKhoang_traVeTrue() {
        assertTrue(PasswordValidator.isValid("Abcdefg1234567"));
    }

    @Test
    void doDai19_duoiBienTren_traVeTrue() {
        assertTrue(PasswordValidator.isValid("Abcdefghi1234567890"));
    }

    @Test
    void doDai20_bienTren_traVeTrue() {
        assertTrue(PasswordValidator.isValid("Abcdefghij1234567890"));
    }

    @Test
    void doDai21_trenBienTren_traVeFalse() {
        assertFalse(PasswordValidator.isValid("Abcdefghij12345678901"));
    }

    @Test
    void khongCoChuHoa_traVeFalse() {
        assertFalse(PasswordValidator.isValid("abcdefg1"));
    }

    @Test
    void khongCoChuSo_traVeFalse() {
        assertFalse(PasswordValidator.isValid("Abcdefgh"));
    }

    @Test
    void khongCoChuHoaVaChuSo_traVeFalse() {
        assertFalse(PasswordValidator.isValid("abcdefgh"));
    }
}
