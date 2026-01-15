package model;

import java.util.Arrays;

public class Sale {
	String client;
	Product[] products;
	Amount amount;
        double Amount;

	public Sale(String client, Product[] products, Amount amount) {
		super();
		this.client = client;
		this.products = products;
		this.amount = amount;
                this.Amount = amount.getValue();
	}

	public String getClient() {
		return client;
	}

	public void setClient(String client) {
		this.client = client;
	}

	public Product[] getProducts() {
		return products;
	}

	public void setProducts(Product[] products) {
		this.products = products;
	}

	public Amount getAmount() {
		return amount;
	}
        public double getamount() {
		return Amount;
	}

	public void setAmount(Amount amount) {
		this.amount = amount;
	}
        public void setamount(double amount) {
		this.Amount = amount;
	}

	@Override
	public String toString() {
		return "Sale [client=" + client + ", products=" + Arrays.toString(products) + ", amount=" + amount + "]";
	}

}