package com;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Movie {
	
	private int id;
	private String name;
	private int releaseYear;
	private boolean adult;
	

	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getReleaseYear() {
		return releaseYear;
	}


	public void setReleaseYear(int releaseYear) {
		this.releaseYear = releaseYear;
	}


	public boolean isAdult() {
		return adult;
	}


	public void setAdult(boolean adult) {
		this.adult = adult;
	}


	public Movie(int id, String name, int releaseYear, boolean adult) {
		super();
		this.id = id;
		this.name = name;
		this.releaseYear = releaseYear;
		this.adult = adult;
	}
	

	@Override
	public String toString() {
		return "Movie [id=" + id + ", name=" + name + ", releaseYear=" + releaseYear + ", adult=" + adult + "]";
	}


	public static void main(String[] args) {
		
		Movie m1 = new Movie(1,"Chak de", 2005, true);
		Movie m2 = new Movie(99,"Ra one", 2014, false);
		Movie m3 = new Movie(44,"Spongebob", 2005, false);
		Movie m4 = new Movie(44,"Spongebob", 2006, false);
		Movie m5 = new Movie(13,"Titanic", 2009, true);
		Movie m6 = new Movie(12,"2012", 2001, false);
		
		List<Movie> movies = Arrays.asList(m1,m2,m3,m4,m5,m6);
		
		//HashSet<Integer> set = new HashSet<Integer>();
		
		
		// Remove duplicate movie
		
		//	movies.stream().filter(x -> set.add(x.id)).forEach(System.out::println);
		
		// Modify name of the movie by appending ID at start of Movie name .... Eg: "99.Ra one"
		
//		movies.stream().map(x -> {
//			x.name = x.id+"."+x.name;
//			return x;
//		}).forEach(System.out::println);
		
		// Return movies based on whether adult or not, filter non adult films
		
		//	movies.stream().filter(x -> !x.adult).forEach(System.out::println);
		
		// Group movies based on release year
		
		//	movies.stream().collect(Collectors.groupingBy(Movie::getReleaseYear)).entrySet().forEach(System.out::println);
		
		// Convert the list into a map by keeping ID as the key and keep existing key 
		
		//movies.stream().collect(Collectors.toMap(Movie::getId, Function.identity(), (existing, replacing) -> replacing)).entrySet().forEach(System.out::println);
		
		// sort movies on the basis of release year 
		
		//	movies.stream().sorted(Comparator.comparingInt(Movie::getReleaseYear)).forEach(System.out::println);
		
		
		// Get max/min based on any property
		System.out.println(movies.stream().min(Comparator.comparingInt(Movie::getReleaseYear)));
	
	
	}
	

}
