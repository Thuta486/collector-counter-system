package model;

public class Order extends Item {

	private static final long serialVersionUID = 1L;
	private int order_id;
	private int customer_id;
	private String customer_name;
	private int service_id;
	private String pickup_time;
	private int collector_id;
	private String collector_name;
	private String order_date;
	private float total_price;
	private String order_status;
	private int item_id;
	private int qunatity;
	private float each_total_price;
	private String category_name;
	private String phone;
	private String collector_phone;
	private float charges_fees;

	public float getCharges_fees() {
		return charges_fees;
	}

	public void setCharges_fees(float charges_fees) {
		this.charges_fees = charges_fees;
	}

	public String getCollector_phone() {
		return collector_phone;
	}

	public void setCollector_phone(String collector_phone) {
		this.collector_phone = collector_phone;
	}

	public String getCollector_name() {
		return collector_name;
	}

	public void setCollector_name(String collector_name) {
		this.collector_name = collector_name;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getCategory_name() {
		return category_name;
	}

	public void setCategory_name(String category_name) {
		this.category_name = category_name;
	}

	public String getCustomer_name() {
		return customer_name;
	}

	public void setCustomer_name(String customer_name) {
		this.customer_name = customer_name;
	}

	public String getPickup_time() {
		return pickup_time;
	}

	public void setPickup_time(String pickup_time) {
		this.pickup_time = pickup_time;
	}

	public int getOrder_id() {
		return order_id;
	}

	public void setOrder_id(int order_id) {
		this.order_id = order_id;
	}

	public int getCustomer_id() {
		return customer_id;
	}

	public void setCustomer_id(int customer_id) {
		this.customer_id = customer_id;
	}

	public int getService_id() {
		return service_id;
	}

	public void setService_id(int service_id) {
		this.service_id = service_id;
	}

	public int getCollector_id() {
		return collector_id;
	}

	public void setCollector_id(int collector_id) {
		this.collector_id = collector_id;
	}

	public String getOrder_date() {
		return order_date;
	}

	public void setOrder_date(String order_date) {
		this.order_date = order_date;
	}

	public float getTotal_price() {
		return total_price;
	}

	public void setTotal_price(float total_price) {
		this.total_price = total_price;
	}

	public String getOrder_status() {
		return order_status;
	}

	public void setOrder_status(String order_status) {
		this.order_status = order_status;
	}

	public int getItem_id() {
		return item_id;
	}

	public void setItem_id(int item_id) {
		this.item_id = item_id;
	}

	public int getQunatity() {
		return qunatity;
	}

	public void setQunatity(int qunatity) {
		this.qunatity = qunatity;
	}

	public float getEach_total_price() {
		return each_total_price;
	}

	public void setEach_total_price(float each_total_price) {
		this.each_total_price = each_total_price;
	}

}
