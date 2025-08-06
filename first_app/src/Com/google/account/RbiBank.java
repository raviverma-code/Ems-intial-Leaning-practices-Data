package Com.google.account;

public class RbiBank extends SbiBank {
	@Override

	void bankingMode() {
		System.out.println("online ");
	}

	@Override
	void cash() {
		System.out.println("5000");

	}

	void rate() {
		System.out.println("6%");
	}

	public static void main(String[] args) {
		SbiBank sbi = new SbiBank();
		RbiBank rbi = new RbiBank();

		sbi.bankingMode();
		sbi.cash();
		sbi.rate();

		rbi.bankingMode();
		rbi.cash();
		rbi.rate();
	}

}
