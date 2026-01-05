package service;
import java.io.BufferedReader;
import java.util.*;
import java.io.IOException;
import java.io.FileReader;
import java.io.FileNotFoundException;
public class DataLoader {
	//private String configFilePath = "src/main/resources/config/config.ini";
	String configFilePath;
	String delimiter;
	String dataPath;
	String metaDataPath;
	public DataLoader(String filePath,String delimiter) {
		this.configFilePath = filePath;
		this.delimiter = delimiter;
		generatePaths();
	}
	public DataLoader() {
	}
	private void generatePaths() {//we get the needed path from the config.ini(metadata or data)
		try {
			BufferedReader configInput = new BufferedReader(new FileReader(configFilePath));
			String line =  configInput.readLine();
			String line2 = configInput.readLine();
			configInput.close();
			dataPath = line.split("=")[1];
			metaDataPath =line2.split("=")[1];
		}catch(FileNotFoundException e) {
			System.out.println(e);
		}catch(IOException w) {
			System.out.println(w);
		}
	}
	public ArrayList<String[]> load(String path,String delimiter){
		ArrayList<String[]> lines = new ArrayList<>();
		if(path==null|delimiter==null) {
			return lines;
		}
		try {
			BufferedReader input = new BufferedReader(new FileReader(path));
			String line = input.readLine();
			String[] splitedLine;
			while(line!=null) {
				splitedLine = line.split(delimiter);
				lines.add(splitedLine);
				line = input.readLine();

			}
			input.close();
		}catch(FileNotFoundException e) {
			System.out.println(e);
		}catch(IOException w) {
			System.out.println(w);
		}
		return lines;
	}
	public ArrayList<String[]> loadData(){
		return load(dataPath,delimiter);
	}
	public ArrayList<String[]> loadMetaData(){
		return load(metaDataPath,delimiter);
	}
	
	public static void main(String[] args) {
		DataLoader loadee = new DataLoader("src/main/resources/config/config.ini","\t");
		long start = System.currentTimeMillis();
		System.out.println(loadee.loadData().get(1)[2]);
		long end = System.currentTimeMillis();
		System.out.println("Execution time: " + (end - start) + " ms");
		
	}
}

