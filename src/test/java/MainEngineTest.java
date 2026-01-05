import static org.junit.Assert.*;

import java.util.List;

import org.junit.Before;
import org.junit.Test;

import controller.MainEngine;
import service.*;
import dto.*;

public class MainEngineTest {
	MainStorage storage;
	MainEngine testEngine;
	MainEngine engine;
	MainEngine failEngine;
	int numberOfYears;
	int numberOfYears2;
	@Before
	public void setUp() throws Exception {
		//ID: T3_V1 setUp
		testEngine = new MainEngine();
		//ID: T3_V0+T3_V2 setUp
		engine = new MainEngine();
		String testDataPath = "src/test/resources/sample_data.tsv";
		String testMetaDataPath = "src/test/resources/metadata.tsv";
		DataLoader loader = new DataLoader();
		storage = new MainStorage(loader.load(testDataPath, "\t"),loader.load(testMetaDataPath, "\t"));
		engine.setStorage(storage);
		//ID: T3_V2 setUp
		failEngine = new MainEngine();
	}
	//ID: T3_V0 (Happy Day-Full Test Data Without Config)
	@Test
	public void testEngineFullData() throws Exception{
		//listYears() method
		assertTrue("The list of years must contain 3 year objects",engine.listYears().size()==3);
		assertEquals(1960,engine.listYears().get(0).getYear());
		assertEquals(1962,engine.listYears().get(2).getYear());
		//listProducts() method
		assertTrue("List of products must have 5 products",engine.listProducts().size()==5);
		assertEquals("Oil",engine.listProducts().get(0).getName());
		assertEquals("Gold",engine.listProducts().get(4).getName());
		//getYearMeasurements(int year) method
		assertEquals(1.63,engine.getYearMeasurements(1960).getMeasurements().get(0).getValue(),0);
		assertEquals(0.91,engine.getYearMeasurements(1960).getMeasurements().get(4).getValue(),0);
		assertEquals(1.52,engine.getYearMeasurements(1962).getMeasurements().get(0).getValue(),0);
		assertEquals(0.92,engine.getYearMeasurements(1962).getMeasurements().get(4).getValue(),0);
		//getProductMeasurements(String productName) method
		assertEquals(1.63,engine.getProductMeasurements("Oil").getMeasurements().get(0).getValue(),0);
		assertEquals(1.52,engine.getProductMeasurements("Oil").getMeasurements().get(2).getValue(),0);
		assertEquals(0.91,engine.getProductMeasurements("Gold").getMeasurements().get(0).getValue(),0);
		assertEquals(0.92,engine.getProductMeasurements("Gold").getMeasurements().get(2).getValue(),0);
		//filterProductMeasurements(String productName, int minYear, int maxYear) method
		assertTrue("Method must return a productDTO object with a list with 21 measurements",engine.filterProductMeasurements("Oil",1960,1961).getMeasurements().size()==2);
		assertEquals(1.63,engine.filterProductMeasurements("Oil",1960,1961).getMeasurements().get(0).getValue(),0);
		assertEquals(1.57,engine.filterProductMeasurements("Oil",1960,1961).getMeasurements().get(1).getValue(),0);
		assertTrue("Method must return a productDTO object with a list with 21 measurements",engine.filterProductMeasurements("Gold",1961,1962).getMeasurements().size()==2);
		assertEquals(0.89,engine.filterProductMeasurements("Gold",1961,1962).getMeasurements().get(0).getValue(),0);
		assertEquals(0.92,engine.filterProductMeasurements("Gold",1961,1962).getMeasurements().get(1).getValue(),0);
		assertTrue("The returned ProductDTO's measurements should be zero",engine.filterProductMeasurements("Oil",0,0).getMeasurements().size()==0);
		//reportProductHighlights(String productAlias) method
		assertTrue("Oil should have highlights",engine.reportProductHighlights("Oil").size()>0);
		assertTrue("Gold should have highlights",engine.reportProductHighlights("Gold").size()>0);
		assertEquals("Oil rises ",engine.reportProductHighlights("Oil").get(0).getHeadline());
		assertEquals(" Oil stabilizes",engine.reportProductHighlights("Oil").get(1).getHeadline());
		assertTrue("Natural gas should not have highlights",engine.reportProductHighlights("NaturalGas").size()==0);
		//reportCategoryHighlights(String category) method
		assertTrue("Energy should have 2 highlights",engine.reportCategoryHighlights("Energy").size()==2);
		assertTrue("AgriculturalProducts should have 3 highlights",engine.reportCategoryHighlights("AgriculturalProducts").size()==3);
		assertEquals("Oil rises ",engine.reportCategoryHighlights("Energy").get(0).getHeadline());
		assertEquals(" Oil stabilizes",engine.reportCategoryHighlights("Energy").get(1).getHeadline());
		//List<ProductStatsDTO> computeProductStats() method
		assertTrue("Should return the stats of 5 products",engine.computeProductStats().size()==5);
		assertEquals("Oil",engine.computeProductStats().get(0).getProduct());
		assertEquals("Gold",engine.computeProductStats().get(4).getProduct());
		assertEquals(1.63,engine.computeProductStats().get(0).getMax(),0);
		assertEquals(1.52,engine.computeProductStats().get(0).getLastValue(),0);
		assertEquals(1.52,engine.computeProductStats().get(0).getMin(),0);
		assertEquals(1.573,engine.computeProductStats().get(0).getAverage(),0.001);
		assertEquals(0.92,engine.computeProductStats().get(4).getMax(),0);
		assertEquals(0.89,engine.computeProductStats().get(4).getMin(),0);
		assertEquals(0.92,engine.computeProductStats().get(4).getLastValue(),0);
		assertEquals(0.906,engine.computeProductStats().get(4).getAverage(),0.001);
		//computeTop10ProductAppearances() method
		assertEquals("Oil",engine.computeTop10ProductAppearances().get(0).getName());
		assertEquals(2,engine.computeTop10ProductAppearances().get(0).getCount());
		assertEquals("Gold",engine.computeTop10ProductAppearances().get(3).getName());
		assertEquals(2,engine.computeTop10ProductAppearances().get(3).getCount());
		//computeTop10CategoryAppearances() method
		assertEquals("Energy",engine.computeTop10CategoryAppearances().get(0).getName());
		assertEquals(2,engine.computeTop10CategoryAppearances().get(0).getCount());
		assertEquals("AgriculturalProducts",engine.computeTop10CategoryAppearances().get(1).getName());
		assertEquals(3,engine.computeTop10CategoryAppearances().get(1).getCount());
		//reportAllYearsAllProductPrices() method
		assertTrue("The list of years must contain 3 year objects",engine.reportAllYearsAllProductPrices().size()==3);
		assertEquals(1960,engine.reportAllYearsAllProductPrices().get(0).getYear());
		assertEquals(1962,engine.reportAllYearsAllProductPrices().get(2).getYear());
		assertEquals("Oil",engine.reportAllYearsAllProductPrices().get(0).getMeasurements().get(0).getProductName());
		assertEquals("Gold",engine.reportAllYearsAllProductPrices().get(2).getMeasurements().get(4).getProductName());
		assertEquals(1.63,engine.reportAllYearsAllProductPrices().get(0).getMeasurements().get(0).getValue(),0);
		assertEquals(0.91,engine.reportAllYearsAllProductPrices().get(0).getMeasurements().get(4).getValue(),0);
		assertEquals(1.52,engine.reportAllYearsAllProductPrices().get(2).getMeasurements().get(0).getValue(),0);
		assertEquals(0.92,engine.reportAllYearsAllProductPrices().get(2).getMeasurements().get(4).getValue(),0);	
	}
	//ID: T3_V1 (Happy Day-Initialization)
	@Test
	public void testEngineHappyDayInitialization() throws Exception{
		//initializeFromIni(path,delimiter)
		assertTrue("method must return number of years(64)", testEngine.initializeFromIni("src/main/resources/config/config.ini","\t")==64);
		assertTrue("Storage data aren't empty",testEngine.getStorage().getData().size()!=0);
		//loadFile(path,delimiter)
		testEngine.loadFile("src/test/resources/sample_data.tsv","\t");
		assertTrue("Storage data aren't empty",testEngine.getStorage().getData().size()!=0);
	}
	//ID: T3_V2 (Rainy day Test-Wrong Data)
	@Test
	public void testEngineRainyDay() throws Exception{
		//initializeFromIni(path,delimiter)
		assertEquals(0,failEngine.initializeFromIni("anything","anything"));
		//loadFile(path,delimiter)
		failEngine.loadFile("", "");
		assertTrue("Storage data are empty",failEngine.getStorage().getData().size()==0);
		//listYears() method
		assertTrue("Empty engine should return empty list",failEngine.listYears().isEmpty());
		//listProducts() method
		assertTrue("Empty engine should return null",failEngine.listProducts().isEmpty());
		//getYearMeasurements() method
		assertNull("Method must return null when wrong year inserted",engine.getYearMeasurements(1));
		//getProductMeasurements() method
		assertNull("Method must return null when wrong product name inserted",engine.getProductMeasurements("something"));
		//filterProductMeasurements() method
		assertNull("Method must return null when wrong product name inserted",engine.filterProductMeasurements("something", 1960, 1990));
		//reportProductHighlights() method
		assertTrue("A non product name inserted should return an empty list",engine.reportProductHighlights("Something").size()==0);
		//reportCategoryHighlights() method
		assertTrue("A non category name inserted should return an empty list",engine.reportCategoryHighlights("Something").size()==0);
		//computeProductStats() method
		assertTrue("Method without data must return empty list",failEngine.computeProductStats().isEmpty());
		//computeTop10ProductAppearances method
		assertTrue("Method without data must return empty list",failEngine.computeTop10ProductAppearances().isEmpty());
		//computeTop10CategoryAppearances method
		assertTrue("Method without data must return empty list",failEngine.computeTop10CategoryAppearances().isEmpty());
		//reportAllYearsAllProductPrices() method
		assertTrue("Empty engine should return empty list",failEngine.reportAllYearsAllProductPrices().isEmpty());	
	}
}
