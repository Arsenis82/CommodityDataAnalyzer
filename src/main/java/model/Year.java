package model;
import java.util.*;
import java.util.regex.Pattern;

public class Year {
	private int year;
	private List<Measurement> measurements;
	private String top10Aliases;
	private String top10Headlines;
	public Year(int year,ArrayList<Measurement> list,String top10Aliases,String top10Headlines) {
		this.year = year;
		measurements = list;
		this.top10Aliases = top10Aliases;
		this.top10Headlines = top10Headlines;
	}
	public Year(String year,ArrayList<Measurement> list,String top10Aliases,String top10Headlines) {
		this.year = Integer.parseInt(year);
		measurements = list;
		this.top10Aliases = top10Aliases;
		this.top10Headlines = top10Headlines;
	}
	public int getYear() {
		return this.year;
	}
	public List<Measurement> getMeasurements(){
		return measurements;
	}
	public List<String> getTop10Aliases() {
		List<String> topAliasesList = new ArrayList<>();
		for(String alias :top10Aliases.split(",")) {
			if(alias.contains("\"")) {
				alias =alias.replace("\"", "");
			}
			topAliasesList.add(alias.trim());
		}
		return  topAliasesList;
	}
	public List<String> getTop10HeadLines() {
		List<String> topHeadlinesList = new ArrayList<>();
		for(String headLine :top10Headlines.split(Pattern.quote("|"))) {
			topHeadlinesList.add(headLine);
		}
		return topHeadlinesList;
	}
	public static void main(String[] args) {
		ArrayList<Measurement> list = new ArrayList<>();
		Year year = new Year("2025",list,"\"Oil, Gold, Wheat, Coffee, Cotton, Sugar, Steel, Copper, Rubber, Silver\"","Oil Prices Surge Amid Middle East Tensions | Gold Demand Increases as Inflation Rises | Wheat Production Hits Record High |sss");
		System.out.println(year.getTop10Aliases());
		}
}
