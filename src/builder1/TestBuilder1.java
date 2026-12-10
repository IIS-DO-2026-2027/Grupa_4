package builder1;

public class TestBuilder1 {

	public static void main(String[] args) {
		PizzaChef chef = new PizzaChef(new SeafoodPizzaBuilder());
		
		System.out.println(chef.makePizza());

	}

}
