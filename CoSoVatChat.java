package iuh.fit.oop;

public class CoSoVatChat {
	
	private String ma;
	private ChatLieu chatLieu;
	private KichCo kichCo;
	private int soChan;

	public CoSoVatChat() {
	}

	public CoSoVatChat(String ma, ChatLieu chatLieu, KichCo kichCo, int soChan) {
		this.ma = ma;
		this.chatLieu = chatLieu;
		this.kichCo = kichCo;
		this.soChan = soChan;
	}

	public String getMa() {
		return ma;
	}

	public void setMa(String ma) {
		if(ma == null || ma.isEmpty()) {
			throw new IllegalArgumentException("Ma khong duoc rong!");
		}
		this.ma = ma;
	}

	public ChatLieu getChatLieu() {
		return chatLieu;
	}

	public void setChatLieu(ChatLieu chatLieu) {
		this.chatLieu = chatLieu;
	}

	public KichCo getKichCo() {
		return kichCo;
	}

	public void setKichCo(KichCo kichCo) {
		this.kichCo = kichCo;
	}

	public int getSoChan() {
		return soChan;
	}

	public void setSoChan(int soChan) {
		if(soChan <= 0) {
			throw new IllegalArgumentException("So chan phai lon hon 0!");
		}
		this.soChan = soChan;
	}
	
	public double canNang() {
		return 0;
	}
	
	@Override
    public String toString() {
        return String.format("%-5s | %-8s | %-6s | %-7d",
                ma, chatLieu, kichCo, soChan);
    }
	
}
