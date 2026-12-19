import java.util.ArrayList;
import java.util.List;

public class LaptopService {
    private final List<Laptop> danhSach = new ArrayList<>();

    public void them(Laptop laptop) {
        danhSach.add(laptop);
    }

    public Laptop timTheoMa(String ma) {
        for (Laptop laptop : danhSach) {
            if (laptop.getMa().equals(ma)) {
                return laptop;
            }
        }
        return null;
    }

    public Laptop sua(Laptop laptopMoi) {
        if (laptopMoi == null) {
            throw new IllegalArgumentException("Laptop không được null");
        }
        Laptop laptopCu = timTheoMa(laptopMoi.getMa());
        if (laptopCu == null) {
            throw new IllegalArgumentException("Mã laptop không tồn tại");
        }
        if (laptopMoi.getRam() < 4 || laptopMoi.getRam() > 64) {
            throw new IllegalArgumentException("RAM phải từ 4 đến 64 GB");
        }
        laptopCu.setTen(laptopMoi.getTen());
        laptopCu.setHang(laptopMoi.getHang());
        laptopCu.setRam(laptopMoi.getRam());
        laptopCu.setGia(laptopMoi.getGia());
        return laptopCu;
    }

    public List<Laptop> getDanhSach() {
        return danhSach;
    }
}
