package model;

public class Measurement {
	private int year;
	private String productName;
	private double value;
	public Measurement(String year,String productName,String value) {
		this.year = Integer.parseInt(year);
		this.productName = productName;
		this.value =Double.parseDouble(value);
	}
	public int getYear() {
		return this.year;
	}
	public double getValue() {
		return this.value;
	}
	public String getProductName() {
		return productName;
	}
}
