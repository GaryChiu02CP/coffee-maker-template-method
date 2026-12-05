/**
 * The Template Method base class. The recipe is final so every coffee follows
 * the required order, while subclasses supply only their unique steps.
 */
public abstract class CoffeeMaker {
    public final void makeCoffee() {
        boilWater();
        brewEspresso();
        addIngredients();
        finalTouch();
    }

    private void boilWater() {
        System.out.println("Boil water");
    }

    private void brewEspresso() {
        System.out.println("Brew espresso");
    }

    protected abstract void addIngredients();

    protected abstract void finalTouch();
}
