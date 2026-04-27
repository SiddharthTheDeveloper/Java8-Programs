package com.java8programs;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class WordFrequencyTracker {
	Map<String, Long> collect9;

	public void process(String text) {
		collect9 = Arrays.stream(text.split(" ")).map(e -> e.toLowerCase())
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		System.out.println(collect9);
		long count = collect9.entrySet().stream().filter(e -> "java".matches(e.getKey())).count();
		System.out.println(count);
	}

	public List<String> topN(int n) {
		List l = null;

		l = collect9.entrySet().stream().sorted(Comparator.comparingLong(Map.Entry<String, Long>::getValue).reversed())
				.limit(2).collect(Collectors.toList());

		System.out.println(l);

		return l;

	}

	public int getFrequency(String word) {
		return collect9.getOrDefault(word, 0L).intValue();

	}

	public static void main(String[] args) {

		String s2 = "Java is great and java is fun java is powerfull and interesting";
		WordFrequencyTracker wordFrequencyTracker = new WordFrequencyTracker();

		wordFrequencyTracker.process(s2);

		System.out.println(wordFrequencyTracker.getFrequency("java"));
		System.out.println(wordFrequencyTracker.topN(2));

	}

}
