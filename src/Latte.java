/** Example extension proving that new coffees do not modify CoffeeMaker. */
public class Latte extends CoffeeMaker {
    @Override
    protected void addIngredients() {
        System.out.println("Add steamed milk");
    }

    @Override
    protected void finalTouch() {
        System.out.println("Add milk foam");
    }
}
