package com.preparation.eightfeature;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.List;

public class ChatGptJavaStreamProblems {
	

	public void problems() {
	List<String> names = Arrays.asList(
		    "Sachin", "Rahul", "Suresh", "Amit", "Sunil"
		);
	
	List<String> collect = names.stream().filter(s -> s.startsWith("A")).collect(Collectors.toList());
	List<String> upper = names.stream().map(s -> s.toUpperCase()).collect(Collectors.toList());
	List<String> length = names.stream().filter(s -> s.length()>5).collect(Collectors.toList());
	long no = names.stream().filter(s -> s.startsWith("A")).count();
	
	System.out.println(collect);
	System.out.println(upper);
	System.out.println(length);
	System.out.println(no);
}
	
	public void numbers() {
		List<Integer> numbers = Arrays.asList(5, 2, 8, 1, 9, 3);
		List<Integer> collect = numbers.stream().sorted().collect(Collectors.toList());
		List<Integer> collect2 = numbers.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		List<Integer> collect3 = numbers.stream().filter(n -> n% 2== 0).collect(Collectors.toList());
		List<Integer> collect4 = numbers.stream().filter(n -> n% 2 != 0).collect(Collectors.toList());
		Optional<Integer> max = numbers.stream().max(Integer::compareTo);
		Optional<Integer> min = numbers.stream().min(Integer::compareTo);
		
		System.out.println(collect);
		System.out.println(collect2);
		System.out.println(collect3);
		System.out.println(collect4);
		System.out.println(max);
		System.out.println(min);
	}
	
	public void inter() {
		List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 4, 5, 1, 6);
		Map<Integer, Long> collect = numbers.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		for(Map.Entry<Integer, Long> ab : collect.entrySet()) {
			if(ab.getValue() > 1) {
				System.out.print(ab.getKey());
			}
		}
		List<Integer> collect2 = numbers.stream().distinct().collect(Collectors.toList());
		Optional<Integer> collect3 = numbers.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst();
		int sum = numbers.stream().mapToInt(Integer::intValue).sum();
		OptionalDouble average = numbers.stream().mapToInt(Integer::intValue).average();
		List<Integer> collect4 = numbers.stream().filter(n -> n > 5).map(n -> n * 2).collect(Collectors.toList());
		
		System.out.println(collect2);
		System.out.println(collect3);
		System.out.println(sum);
		System.out.println(average);
		System.out.println(collect4);
	}
	
	public void strs() {
		List<String> names = Arrays.asList("Java", "Spring", "Microservices");
		String collect = names.stream().collect(Collectors.joining(", "));
		System.out.println(collect);
	}
	
	public void advance() {
		String input = "programming";
		Map<Character, Long> collect = input.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println(collect.entrySet());
		Map<Character, Long> collect2 = input.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap :: new, Collectors.counting()));
		for(Entry<Character, Long> abc : collect2.entrySet()) {
			if(abc.getValue() >= 2) {
			System.out.print(abc.getKey());
			}
		}
	}
	
	
	public static void main(String[] args) {
		ChatGptJavaStreamProblems abc = new ChatGptJavaStreamProblems();
		//abc.problems();
	//	abc.numbers();
	//	abc.inter();
		abc.advance();
	}
	
}
