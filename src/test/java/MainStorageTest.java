import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;
import java.util.*;

import service.*;
import model.*;

public class MainStorageTest {
	MainStorage storage;
	MainStorage storage2;
	MainStorage failStorage;

	@Before
	public void setUp() throws Exception {
		String testDataPath = "src/test/resources/sample_data.tsv";
		String testMetaDataPath = "src/test/resources/metadata.tsv";
		DataLoader loadee = new DataLoader();
		storage2 = new MainStorage(loadee.load(testDataPath,"\t"));
		storage = new MainStorage(loadee.load(testDataPath,"\t"),loadee.load(testMetaDataPath,"\t"));
		ArrayList<String[]> emptyList = new ArrayList<>();
		failStorage = new MainStorage(emptyList,emptyList);
		
	}
	// ID: T2_V0 (Happy Day-Full Info)
	@Test
	public void testStorageHappyDay() {
		//testing storage with both data and metaData as information
		//testing getYearList() method
		assertNotNull("The method should return a List",storage.getYearList());
		assertTrue("The yearList should hava 3 years",storage.getYearList().size()==3);
		assertEquals(1960,storage.getYearList().get(0).getYear());
		assertEquals(1962,storage.getYearList().get(2).getYear());
		//testing getProductList() method
		assertNotNull("The method should return a List",storage.getProductList());
		assertTrue("The productList should hava 5 products",storage.getProductList().size()==5);
		assertEquals("Oil",storage.getProductList().get(0).getName());
		assertEquals(3,storage.getProductList().get(0).getMeasurements().size());
		assertEquals("Gold",storage.getProductList().get(4).getName());
		//testing getData() method
		assertNotNull("The method should return a List",storage.getData());
		//testing getMetaData() method
		assertNotNull("Method should return a list",storage.getMetaData());	
	}
	// ID: T2_V1 (Happy Day-Only Data)
	@Test
	public void testStorageWithOnlyData() {
		//testing storage with only data as information as input
		assertNull("Method should return null",storage2.getMetaData());
		//testing getYearList() method
		assertTrue("The yearList should hava 3 years",storage2.getYearList().size()==3);
		assertEquals(1960,storage2.getYearList().get(0).getYear());
		assertEquals(1962,storage2.getYearList().get(2).getYear());
		//testing getProductList() method
		assertNotNull("The method should return a List",storage2.getProductList());
		assertTrue("The productList should hava 5 products",storage2.getProductList().size()==5);
		assertEquals("Crude oil (average)",storage2.getProductList().get(0).getName());
		assertEquals(3,storage2.getProductList().get(0).getMeasurements().size());
		assertEquals("Tea (avg 3 auctions)",storage2.getProductList().get(3).getName());
		//testing getData() method
		assertNotNull("The method should return a List",storage2.getData());
	}
	// ID: T2_V2 (Rainy Day-No input)
	@Test
	public void testStorageRainyDay() {
		//testing storage with wrong data as information as input
		assertTrue("The yearList should be empty",failStorage.getYearList().size()==0);
		assertTrue("The productList should be empty",failStorage.getProductList().size()==0);
		assertTrue("The data list should be empty",failStorage.getData().size()==0);
		assertTrue("The metadata list should be empty",failStorage.getMetaData().size()==0);
	}

}
