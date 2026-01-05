import static org.junit.Assert.*;

import java.io.IOException;
import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;

import service.DataLoader;

public class DataLoaderTest {
	private DataLoader loader;
	private DataLoader wrongLoader;
	private ArrayList<String[]> data;
	private ArrayList<String[]> wrongData;
	private ArrayList<String[]> metaData;

	@Before
	public void setUp() throws Exception {
		loader = new DataLoader("src/main/resources/config/config.ini","\t");
		wrongLoader = new DataLoader();
	}
	// ID: T1_V0 (Happy Day)
	@Test
	public void testLoadHappyDay() {
		//Testing loadData()
		assertTrue("Data should have 65 lines",loader.loadData().size()==65);
		for(String[] line:loader.loadData()) {
			assertNotNull("Each line should not be null",line);
			for(String elem:line) {
				assertNotNull("Each element from the board should not be null",elem);
			}
		}
		//Testing loadMetaData()
		assertTrue("Data should have more than 1 line",loader.loadMetaData().size()>0);
		assertTrue("Metadata should 31 lines",loader.loadMetaData().size()==31);
		for(String[] line:loader.loadMetaData()) {
			assertNotNull("Each line should not be null",line);
			for(String elem:line) {
				assertNotNull("Each element from the board should not be null",elem);
			}
		}
		//Testing load(String path,String delimeter)
		data =loader.load("src/test/resources/sample_data.tsv","\t");
		metaData = loader.load("src/test/resources/metadata.tsv","\t");

		
		assertTrue("Data should have 4 lines",data.size()==4);
		assertTrue("Metadata should have 5 lines",metaData.size()==5);
		assertEquals("year",data.get(0)[0]);
		assertEquals("News Headline",data.get(0)[7]);
		assertEquals("1962",data.get(3)[0]);
		assertEquals("Crude oil (average)",metaData.get(0)[0]);
		assertEquals("Oil",metaData.get(0)[1]);
		assertEquals("Energy",metaData.get(0)[2]);
		assertEquals("Gold",metaData.get(4)[0]);
		assertEquals("Gold",metaData.get(4)[1]);
		assertEquals("PreciousMetals",metaData.get(4)[2]);
		
	}
	// ID: T1_V1 (Rainy Day)
	@Test
	public void testLoadRainyDay() {
		//Testing load(String path,String delimeter)
		wrongData =loader.load("anything", "anything");
		assertTrue("Wrong data inserted means an empty list returned",wrongData.isEmpty());
		//Testing loadData()
		assertEquals(0,wrongLoader.loadData().size());
		//Testing loadMetaData()
		assertEquals(0,wrongLoader.loadMetaData().size());
	}

}
