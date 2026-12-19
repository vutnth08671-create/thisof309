import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LaptopServiceTest {

    private LaptopService service;

    @BeforeEach
    void setUp() {
        service = new LaptopService();
        service.them(new Laptop("LT01", "ThinkPad E14", "Lenovo", 8, 15000000f));
    }

    @Test
    void suaRam4_bienDuoi_thanhCong() {
        Laptop ketQua = service.sua(new Laptop("LT01", "ThinkPad E14", "Lenovo", 4, 15000000f));
        assertEquals(4, ketQua.getRam());
    }

    @Test
    void suaRam5_trenBienDuoi_thanhCong() {
        Laptop ketQua = service.sua(new Laptop("LT01", "ThinkPad E14", "Lenovo", 5, 15000000f));
        assertEquals(5, ketQua.getRam());
    }

    @Test
    void suaRam32_giuaKhoang_thanhCong() {
        Laptop ketQua = service.sua(new Laptop("LT01", "ThinkPad X1", "Lenovo", 32, 30000000f));
        assertEquals(32, ketQua.getRam());
        assertEquals("ThinkPad X1", ketQua.getTen());
        assertEquals(30000000f, ketQua.getGia());
    }

    @Test
    void suaRam63_duoiBienTren_thanhCong() {
        Laptop ketQua = service.sua(new Laptop("LT01", "ThinkPad E14", "Lenovo", 63, 15000000f));
        assertEquals(63, ketQua.getRam());
    }

    @Test
    void suaRam64_bienTren_thanhCong() {
        Laptop ketQua = service.sua(new Laptop("LT01", "ThinkPad E14", "Lenovo", 64, 15000000f));
        assertEquals(64, ketQua.getRam());
    }

    @Test
    void suaRam3_duoiBienDuoi_nemNgoaiLe() {
        assertThrows(IllegalArgumentException.class,
                () -> service.sua(new Laptop("LT01", "ThinkPad E14", "Lenovo", 3, 15000000f)));
        assertEquals(8, service.timTheoMa("LT01").getRam());
    }

    @Test
    void suaRam65_trenBienTren_nemNgoaiLe() {
        assertThrows(IllegalArgumentException.class,
                () -> service.sua(new Laptop("LT01", "ThinkPad E14", "Lenovo", 65, 15000000f)));
        assertEquals(8, service.timTheoMa("LT01").getRam());
    }

    @Test
    void suaRamAm_phanVungKhongHopLe_nemNgoaiLe() {
        assertThrows(IllegalArgumentException.class,
                () -> service.sua(new Laptop("LT01", "ThinkPad E14", "Lenovo", -8, 15000000f)));
    }

    @Test
    void suaMaKhongTonTai_nemNgoaiLe() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.sua(new Laptop("LT99", "MacBook Air", "Apple", 16, 25000000f)));
        assertEquals("Mã laptop không tồn tại", ex.getMessage());
    }

    @Test
    void suaMaTonTai_capNhatDungDoiTuong() {
        service.sua(new Laptop("LT01", "IdeaPad 5", "Lenovo", 16, 18000000f));
        Laptop sauKhiSua = service.timTheoMa("LT01");
        assertEquals("IdeaPad 5", sauKhiSua.getTen());
        assertEquals(16, sauKhiSua.getRam());
        assertEquals(1, service.getDanhSach().size());
    }

    @Test
    void suaLaptopNull_nemNgoaiLe() {
        assertThrows(IllegalArgumentException.class, () -> service.sua(null));
    }
}
