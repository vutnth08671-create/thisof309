public class Main {
    public static void main(String[] args) {
        System.out.println(PasswordValidator.isValid("Abc12345"));

        LaptopService service = new LaptopService();
        service.them(new Laptop("LT01", "ThinkPad E14", "Lenovo", 8, 15000000f));
        System.out.println(service.sua(new Laptop("LT01", "ThinkPad E14", "Lenovo", 16, 16000000f)));
    }
}
