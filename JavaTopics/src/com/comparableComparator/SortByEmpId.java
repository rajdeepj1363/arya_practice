package com.comparableComparator;

import java.util.Comparator;

public class SortByEmpId implements Comparator<Employee>{
	
	public int compare(Employee e1, Employee e2)
	{
		if(e1.getId() == e2.getId())
			return 0;
		else if(e1.getId() > e2.getId())
			return 1;
		else
			return -1;
	}
}
