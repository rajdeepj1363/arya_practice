package com.practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Collectors;

public class EvenOddStreamJava8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1,2,3,4,5,6));
		list.stream().filter((num)->num%2 == 0).forEach(System.out::print);;
	}

}
