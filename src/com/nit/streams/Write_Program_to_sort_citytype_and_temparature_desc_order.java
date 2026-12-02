package com.nit.streams;

import java.util.Comparator;
import java.util.List;

public class Write_Program_to_sort_citytype_and_temparature_desc_order {

	public static void main(String[] args) {

		List<City> cityList = List.of(new City("Vizag", "Metro", 30d), new City("Goa", "Non-Metro", 20d),
				new City("Guntur", "Metro", 40d), new City("Hyderabad", "Metro", 35d),
				new City("Banglore", "Metro", 20d));

		List<City> result = cityList.stream()
				.filter(city -> city != null && "Metro".equalsIgnoreCase(city.getCityType()))
				.sorted(Comparator.comparingDouble(City::getTemparature)).toList();
		result.forEach(System.out::println);

	}

}
