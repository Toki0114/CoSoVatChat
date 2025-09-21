package iuh.fit.oop;

public class Ban extends CoSoVatChat{
	private double doDai;
	private double doRong;
	
	public Ban() {
	}

	 public Ban(String ma, ChatLieu chatLieu, KichCo kichCo, int soChan, double doDai, double doRong) {
		super(ma, chatLieu, kichCo, soChan);
		this.doDai = doDai;
		this.doRong = doRong;
	}

	public double getDoDai() {
		return doDai;
	}

	public void setDoDai(double doDai) {
		if(doDai <= 0) {
			throw new IllegalArgumentException("Do dai phai lon hon 0!");
		}
		this.doDai = doDai;
	}

	public double getDoRong() {
		return doRong;
	}

	public void setDoRong(double doRong) {
		if(doRong <= 0) {
			throw new IllegalArgumentException("Do rong phai lon hon 0!");
		}
		this.doRong = doRong;
	}
	
	 public double canNang() {
	        return doDai * doRong * 10 + getSoChan() * 10;
	    }

	 @Override
	    public String toString() {
	        return String.format("%-5s | %-8s | %-6s | %-7d | %-6.2f | %-6.2f | %-8.2f",
	                getMa(), getChatLieu(), getKichCo(), getSoChan(),
	                doDai, doRong, canNang());
	    }
}
