public class Laptop {
    private String ma;
    private String ten;
    private String hang;
    private int ram;
    private float gia;

    public Laptop() {
    }

    public Laptop(String ma, String ten, String hang, int ram, float gia) {
        this.ma = ma;
        this.ten = ten;
        this.hang = hang;
        this.ram = ram;
        this.gia = gia;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getHang() {
        return hang;
    }

    public void setHang(String hang) {
        this.hang = hang;
    }

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    public float getGia() {
        return gia;
    }

    public void setGia(float gia) {
        this.gia = gia;
    }

    @Override
    public String toString() {
        return "Laptop{ma='" + ma + "', ten='" + ten + "', hang='" + hang + "', ram=" + ram + ", gia=" + gia + "}";
    }
}
