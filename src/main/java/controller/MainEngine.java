package controller;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

import dto.CategoryHighlightDTO;
import dto.ProductDTO;
import dto.ProductHighlightDTO;
import dto.ProductStatsDTO;
import dto.Top10AppearanceDTO;
import dto.YearDTO;
import dto.MeasurementDTO;

import service.DataLoader;
import service.MainStorage;

import model.*;
public class MainEngine implements IController {
	private MainStorage storage;
	public void setStorage(MainStorage newStorage) {
		storage = newStorage;
	}
	public MainStorage getStorage() {
		return this.storage;
	}
	private List<String> getCategoriesList() {
		List<String> categoryList= new ArrayList<>();
		for(Product product: storage.getProductList()) {
			if(!categoryList.contains(product.getCategory())) {
				categoryList.add(product.getCategory());
			}
		}
		return categoryList;
	}
	private List<MeasurementDTO> getDTOMeasurementList(List<Measurement> measurements){
		List<MeasurementDTO> listMeasurements = new ArrayList<>();
		for(Measurement measurement: measurements) {
			listMeasurements.add(new MeasurementDTO(measurement.getYear(),measurement.getProductName(),measurement.getValue()));
		}
		return listMeasurements;
	}
	
	public int initializeFromIni(String iniPath, String delimiter) throws IOException{
		DataLoader loader = new DataLoader(iniPath,delimiter);
		storage = new MainStorage(loader.loadData(),loader.loadMetaData());
		return storage.getYearList().size();
	}
	public void loadFile(String path, String delimiter) throws IOException{
		DataLoader loader = new DataLoader();
		storage = new MainStorage(loader.load(path,delimiter));
		
	}
	public List<YearDTO> listYears(){
		List<YearDTO> listYears = new ArrayList<>();
		for(Year year: storage.getYearList()) {
			YearDTO yeardto = new YearDTO(year.getYear(),getDTOMeasurementList(year.getMeasurements()),year.getTop10Aliases(),year.getTop10HeadLines());
			listYears.add(yeardto);
		}
		
		return listYears;
	}
	public List<ProductDTO> listProducts(){
		List<ProductDTO> listProducts = new ArrayList<>();
		for(Product product:storage.getProductList()) {
			ProductDTO productdto = new ProductDTO(product.getName(),getDTOMeasurementList(product.getMeasurements()));
			listProducts.add(productdto);
		}
		return listProducts;
	}
	public YearDTO getYearMeasurements(int year) {
		for(YearDTO yearObject: listYears()) {
			if(yearObject.getYear()==year) {
				return yearObject;
			}
		}
		return null;
	}
	public ProductDTO getProductMeasurements(String productName) {
		for(ProductDTO product: listProducts()) {
			if(product.getName().equals(productName)) {
				return product;
			}
		}
		return null;
	}
	public ProductDTO filterProductMeasurements(String productName, int minYear, int maxYear) {
		ProductDTO chosenProduct = getProductMeasurements(productName);
		if(chosenProduct==null) {
			return null;
		}
		List<MeasurementDTO> filteredMeasurements = new ArrayList<>();
		for(MeasurementDTO measurement: chosenProduct.getMeasurements() ) {
			if(measurement.getYear()<=maxYear&&measurement.getYear()>=minYear) {
				filteredMeasurements.add(measurement);
			}
		}
		return new ProductDTO(productName,filteredMeasurements);
	}
	public List<ProductHighlightDTO> reportProductHighlights(String productAlias){
		List<ProductHighlightDTO> productHighlights = new ArrayList<>();
		for(YearDTO year: listYears()) {
			for(int i = 0;i<year.getTop10Aliases().size();i++) {
				if(year.getTop10Aliases().get(i).equals(productAlias)) {
					ProductHighlightDTO highlightdto = new ProductHighlightDTO(year.getYear(),year.getTop10Headlines().get(i));
					productHighlights.add(highlightdto);
				}
			}
		}
		return productHighlights;
	};
	public List<CategoryHighlightDTO> reportCategoryHighlights(String category){
		List<CategoryHighlightDTO> categoryHighlights = new ArrayList<>();
		for(Year year: storage.getYearList()) {
			for(Product product:storage.getProductList()) {
				if(year.getTop10Aliases().contains(product.getName())) {
					if(product.getCategory().equals(category)) {
						int index = year.getTop10Aliases().indexOf(product.getName());
						CategoryHighlightDTO categoryHighlight = new CategoryHighlightDTO(year.getYear(),product.getName(),year.getTop10HeadLines().get(index));
						categoryHighlights.add(categoryHighlight);
					}
				}
			}
		}
		return categoryHighlights;
	}
	public List<ProductStatsDTO> computeProductStats(){
		List<ProductStatsDTO> productStatsList = new ArrayList<>();
		double min ;
		double max ;
		double average;
		double sum;
		double lastValue ;
		double measurementValue;
		for(ProductDTO product: listProducts()) {
			min=0;
			max=0;
			sum=0;
			List<MeasurementDTO> productMeasurements =product.getMeasurements();
			for(MeasurementDTO measurement:productMeasurements ) {
				measurementValue =measurement.getValue();
				sum+= measurementValue;
				if(min==0) {
					min = measurementValue;
				}
				else if(min>measurementValue) {
						min = measurementValue;
				}
				
				if(max==0) {
					max = measurementValue;
				}
				else if(max<measurementValue) {
					max = measurementValue;
				}
				
				
			}
			lastValue = productMeasurements.get(productMeasurements.size()-1).getValue();
			average = sum/productMeasurements.size();
			ProductStatsDTO productStats = new ProductStatsDTO(product.getName(),min,average,max,lastValue);
			productStatsList.add(productStats);
		}
		return productStatsList;
	}
	public List<Top10AppearanceDTO> computeTop10ProductAppearances(){
		List<ProductHighlightDTO> productHighlights;
		List<Top10AppearanceDTO> top10ProductAppearances = new ArrayList<>();
		for(ProductDTO product: listProducts()) {
			productHighlights= reportProductHighlights(product.getName());
			if(productHighlights.size()!=0) {
				Top10AppearanceDTO topAppearance = new Top10AppearanceDTO(product.getName(),productHighlights.size());
				top10ProductAppearances.add(topAppearance);
			}
		}
		return top10ProductAppearances;
	}
	public List<Top10AppearanceDTO> computeTop10CategoryAppearances(){
		List<CategoryHighlightDTO> categoryHighlights;
		List<Top10AppearanceDTO> top10ProductAppearances = new ArrayList<>();
		for(String category: getCategoriesList()) {
			categoryHighlights=  reportCategoryHighlights(category);
			if(categoryHighlights.size()!=0) {
				Top10AppearanceDTO topAppearance = new Top10AppearanceDTO(category,categoryHighlights.size());
				top10ProductAppearances.add(topAppearance);
			}
		}
		return top10ProductAppearances;
	}
	public List<YearDTO> reportAllYearsAllProductPrices(){
		return listYears();
	}
	public static void main(String[] args) throws IOException{
		MainEngine eng = new MainEngine();
		//System.out.println(eng.initializeFromIni("src/main/resources/config/config.ini","\t"));
		eng.loadFile("src/test/resources/Input/data.tsv","\t");
		//System.out.println(eng.getStorage().getProduct("Platinum").getName());
		System.out.println(eng.listProducts());
	}
}
