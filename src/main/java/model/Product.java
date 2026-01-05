package model;
import java.util.*;

public class Product {
	private String name;
	private String category;
	private List<Measurement> measurements;
	public Product(String name,String type,ArrayList<Measurement> list){
		this.name = name;
		this.category = type;
		this.measurements = list;
	}
	public Product(String name,ArrayList<Measurement> list){
		this.name = name;
		this.measurements = list;
	}
	public String getCategory() {
		return this.category;
	}
	public String getName() {
		return this.name;
	}
	public List<Measurement> getMeasurements(){
		return this.measurements;
	}
	public Measurement getMeasurement(Integer year) {
		for(Measurement m:measurements) {
			if(m.getYear()==year) {
				return m;
			}
		}
		return null;
	}
	public Measurement getMeasurement(String year) {
		for(Measurement m:measurements) {
			if(m.getYear()==Integer.parseInt(year)) {
				return m;
			}
		}
		return null;
	}
}
