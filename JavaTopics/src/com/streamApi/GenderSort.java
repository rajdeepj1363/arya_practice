package com.streamApi;

import java.util.Comparator;

public class GenderSort implements Comparator<Employee> {

	@Override
	public int compare(Employee o1, Employee o2) {
		
		return o2.getGender().compareTo(o1.getGender());
	}

}
