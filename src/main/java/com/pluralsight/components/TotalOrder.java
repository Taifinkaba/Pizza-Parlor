package com.pluralsight.components;

import java.math.BigDecimal;
import java.util.ArrayList;

public class TotalOrder {
    private ArrayList<Product> products;

    public TotalOrder(){
        products = new ArrayList<>();
    }

    public ArrayList<Product> getProducts() {
        return new ArrayList<>(products);
    }

    // add pizza
    public void addPizza(Pizza pizza) {
        products.add(pizza);
    }

    // add drink
    public void addDrink(Drink drink) {
        products.add(drink);
    }

    // add garlic knots
    public void addGarlicKnots(GarlicKnots garlicKnots){
        products.add(garlicKnots);
    }

    // check if we have order
    public boolean hasProducts(){
        return products.size() > 0;
    }

    // cancel order
    public void cancelOrder(){
        products.clear();
    }

    // order total
    public BigDecimal getTotal(){
        BigDecimal total = BigDecimal.ZERO;

        for (Product p : products){
            total = total.add(p.getPrice());
        }

        return total;
    }

    // order description
    public String getDescription() {
        String description = "Order Details:";

        // products
        for(Product p : products){
            description += "\n " + p.getDescription();
            description += "\n--------------------------";
        }

        // total order
        description += "\nOrder Total: $" + getTotal();

        // return it combined
        return description;
    }
}
