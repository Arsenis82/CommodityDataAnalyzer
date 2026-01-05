package service;
import model.Product;
import model.Year;
import model.Measurement;
import java.util.ArrayList;
import java.util.List;
public class MainStorage {
	private ArrayList<String[]> data;
	private ArrayList<String[]> metaData;
	private List<Product> productList;
	private List<Year> yearList;
	public MainStorage(ArrayList<String[]> inputData,ArrayList<String[]> inputMetaData) {
		this.data = inputData;	
		this.metaData = inputMetaData;
		generateProductList();
		generateYearList();
	}
	public MainStorage(ArrayList<String[]> data) {
		//DataLoader loader = new DataLoader();
		this.data = data;	
		generateProductList();
		generateYearList();
	}
	public List<Year> getYearList() {
		return this.yearList;
	}
	public List<Product> getProductList(){
		return this.productList;
	}
	public ArrayList<String[]> getData(){
		return this.data;
	}
	public ArrayList<String[]> getMetaData(){
		return this.metaData;
	}
	private void generateProductList() {
		if(metaData!=null) {
			productList = new ArrayList<>();
			for(int i= 0;i<metaData.size();i++) {
				ArrayList<Measurement> productMeasurements = new ArrayList<>();
				for(String[] line :data.subList(1, data.size())) {
					productMeasurements.add(new Measurement(line[0],metaData.get(i)[1],line[i+1]));
				}
				productList.add(new Product(metaData.get(i)[1],metaData.get(i)[2],productMeasurements));
				
			}
		}
		else if(data!=null&&data.size()>0){
			productList = new ArrayList<>();
			for(int i=1;i<data.get(0).length-2;i++) {
				ArrayList<Measurement> productMeasurements = new ArrayList<>();
				for(String[] line :data.subList(1, data.size())) {
					productMeasurements.add(new Measurement(line[0],data.get(0)[i],line[i]));
				}
				productList.add(new Product(data.get(0)[i],productMeasurements));
			}
		}
		else{
			productList = new ArrayList<>();
		}
	}
	private void generateYearList() {
		yearList = new ArrayList<>();
		for(int i =1 ;i<data.size();i++) {
			ArrayList<Measurement> productMeasurements = new ArrayList<>();
			for(Product product:productList) {
				productMeasurements.add(product.getMeasurement(data.get(i)[0]));
			}
			yearList.add(new Year(data.get(i)[0],productMeasurements,data.get(i)[data.get(i).length-2],data.get(i)[data.get(i).length-1]));
		}
	}
	public static void main(String[] args) {
		DataLoader loader = new DataLoader("src/main/resources/config/config.ini","\t");
		MainStorage s = new MainStorage(loader.loadData(),loader.loadMetaData());
		//System.out.println(s.getProduct("Silver").getMeasurements().get(63).getValue());
		//System.out.println(s.getComodityTopTen("2001"));
	}
	
}

