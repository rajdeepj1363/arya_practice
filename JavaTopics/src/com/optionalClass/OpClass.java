package com.optionalClass;

import java.util.Optional;

public class OpClass {

	public static void main(String[] args)
	{
		Optional<String> op = Optional.ofNullable("");
		op.ifPresent(str->System.out.println(str.length()));
	}
}
