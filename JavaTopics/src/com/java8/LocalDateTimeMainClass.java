package com.java8;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class LocalDateTimeMainClass {

	public static void addDisp(int a)
	{
		System.out.println(a+100);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> arr = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
		String[] arr1 = new String[5];
		arr1[2] = "1";
		
		
		//Method Referencing
		arr.forEach(LocalDateTimeMainClass::addDisp);
		
		//Optional class
		Optional<String> op = Optional.ofNullable(arr1[4]);
		System.out.println(op.isPresent());
		
		// lambda function
		Runnable rOld = new Runnable() {
			public void run()
			{
				System.out.println("Bye");
			}
		};
		rOld.run();
		Runnable r = () -> {
			System.out.println("bye");
		};
		r.run();
		
		//Streams
		
		arr.stream().filter((x)->x%2 == 0).forEach(System.out::println);
		System.out.println("parallel:");
		arr.parallelStream().filter((x)->x%2 == 0).forEach(System.out::println);
		
		//Time API
		
		LocalDate ld = LocalDate.now();
		System.out.println(ld.toString());
		ld = LocalDate.of(2023, Month.FEBRUARY, 17);
		System.out.println(ld.format(DateTimeFormatter.ofPattern("dd-MMM-uuu")));
		ld = LocalDate.now(ZoneId.of("Asia/Kolkata"));
		System.out.println(ld);
		ld = LocalDate.ofEpochDay(1000);
		System.out.println(ld);
		
		LocalTime lt = LocalTime.now();
		System.out.println(lt);
		lt = LocalTime.of(15, 59, 59);
		System.out.println(lt);
		
		LocalDateTime ldt = LocalDateTime.of(2024, 03, 24, 23, 59);
		LocalDateTime ldt1 = LocalDateTime.of(2024, 03, 26, 23, 59);
		System.out.println(ldt.compareTo(ldt1));
	}

}
