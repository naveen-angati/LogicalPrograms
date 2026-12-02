package com.nit.streams;

public class City {

	private String cityName;
	private String cityType;
	private Double temparature;
	
	

	public City(String cityName, String cityType, Double temparature) {
		this.cityName = cityName;
		this.cityType = cityType;
		this.temparature = temparature;
	}

	public String getCityName() {
		return cityName;
	}

	public void setCityName(String cityName) {
		this.cityName = cityName;
	}

	public String getCityType() {
		return cityType;
	}

	public void setCityType(String cityType) {
		this.cityType = cityType;
	}

	public Double getTemparature() {
		return temparature;
	}

	public void setTemparature(Double temparature) {
		this.temparature = temparature;
	}

	@Override
	public String toString() {
		return "City [cityName=" + cityName + ", cityType=" + cityType + ", temparature=" + temparature + "]";
	}

}
