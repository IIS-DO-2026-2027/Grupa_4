package strategy;

public class TestStrategy {

	public static void main(String[] args) {
		ShoppingCart studentShoppingCart = new ShoppingCart(new StudentDiscount());
		ShoppingCart pensionersShoppingCart = new ShoppingCart(new PensionersDiscount());
		
		double amount = 100;
		
		System.out.println("Cena za studente je: " + studentShoppingCart.calculateTotal(amount));
		System.out.println("Cena za penzionere je: " + pensionersShoppingCart.calculateTotal(amount));

		//ObjectOutputStream - klasa u Java programskom jeziku koja omogućava pisanje objekata u tok podataka (strem) - .bin
		//ObjectInputStream 
		
		//BuffredWriter - klasa u Java programskom jeziku koja omogućvanja pisanje podataka u tok podataka (stream) - .txt
		//BuffredReader ....readLine();
	}

}
