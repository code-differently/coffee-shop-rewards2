package mesheikbrown;

public class Purchase {

    private Customer customer;
    private CoffeeItem drink;

    public Purchase(Customer customer, CoffeeItem drink) {
        this.customer = customer;
        this.drink = drink;
    }


    public void completePurchase() {

        // Check for reward
        if (customer.hasReward()) {
            System.out.println("CONGRATS!!! " + customer.getName() +
                    "! Your " + drink.getName() + " is FREE!");
            customer.useReward();
        } else {
            System.out.println(customer.getName() + " purchased a " +
                    drink.getName() + " ($" + drink.getPrice() + ")");
            customer.purchaseDrink();

        }

        // Show progress toward next reward
        System.out.println("Drinks toward reward: " + customer.getDrinksPurchased() + "/5");
    }
}
