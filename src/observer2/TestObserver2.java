package observer2;

public class TestObserver2 {

	public static void main(String[] args) {
		NationalBank bank = new NationalBank();
		ExchangeOffice exchangeOffice = new ExchangeOffice();
		
		bank.addObserver(exchangeOffice);
		
		bank.setEurPrice(117.3 );
		bank.setUsdPrice(105);

	}

}
