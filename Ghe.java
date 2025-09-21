package iuh.fit.oop;

public class Ghe extends CoSoVatChat{
	
	private boolean coTuaGhe;

	public Ghe(String ma, ChatLieu chatLieu, KichCo kichCo, int soChan, boolean coTuaGhe) {
		super(ma, chatLieu, kichCo, soChan);
        this.coTuaGhe = coTuaGhe;
    }
	
	@Override
    public double canNang() {
        return getSoChan() * 10 + (coTuaGhe ? 20 : 0);
    }

	@Override
    public String toString() {
        return String.format("%-5s | %-8s | %-6s | %-7d | %-6b | %-8.2f",
                getMa(), getChatLieu(), getKichCo(), getSoChan(),
                coTuaGhe, canNang());
    }
}
