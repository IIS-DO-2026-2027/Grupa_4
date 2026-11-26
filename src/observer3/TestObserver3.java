package observer3;

public class TestObserver3 {

	public static void main(String[] args) {
		NationalBank bank = new NationalBank();
		ExchangeOffice exchangeOffice = new ExchangeOffice();
		
		bank.addListener(exchangeOffice);
		
		bank.setEurPrice(117);
		bank.setUsdPrice(100);

	}

}
