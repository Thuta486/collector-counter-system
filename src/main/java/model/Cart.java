package model;

public class Cart extends Item {
	
	private static final long serialVersionUID = 1L;
	private int quantity;

	public Cart() {
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

}
