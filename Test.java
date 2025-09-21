package iuh.fit.oop;

public class Test {
    public static void main(String[] args) {
        CoSoVatChat ban1 = new Ban("B01", ChatLieu.GO, KichCo.LON, 4, 2.0, 1.0);
        CoSoVatChat ghe1 = new Ghe("G01", ChatLieu.NHUA, KichCo.NHO, 4, true);

        String header1 = String.format("%-5s | %-8s | %-6s | %-7s | %-6s | %-6s | %-8s",
                "Ma", "ChatLieu", "KichCo", "SoChan", "DoDai", "DoRong", "CanNang");
        System.out.println(header1);
        System.out.println(ban1);

        String header2 = String.format("%-5s | %-8s | %-6s | %-7s | %-6s | %-8s",
                "Ma", "ChatLieu", "KichCo", "SoChan", "Tua", "CanNang");
        System.out.println("\n" + header2);
        System.out.println(ghe1);
    }
}
