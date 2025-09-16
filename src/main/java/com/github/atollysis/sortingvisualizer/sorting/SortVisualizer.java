package com.github.atollysis.sortingvisualizer.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import com.github.atollysis.sortingvisualizer.sorting.enums.Algorithms;
import com.github.atollysis.sortingvisualizer.sorting.enums.SortOrder;
import com.github.atollysis.sortingvisualizer.sorting.units.SortingElement;
import com.github.atollysis.sortingvisualizer.sorting.units.SortingStep;

public class SortVisualizer {
	
	/*
	 * FIELDS
	 */
	
	private static final String DELIMITER = " ";
	private List<SortingElement> sortList;
	private List<SortingStep> steps;
	private Map<Integer, Integer> stepCountMap;
	private Algorithms algorithm;
	private SortOrder sortOrder;
	/*
	 * For Algorithms to use and create sorting steps.
	 * For the visualization steps, see VizManager.
	 */
	private int currStep;		// Starts at 1
	private int currIteration;	// Starts at 0 (for unsorted)
	
	/*
	 * CONSTRUCTOR
	 */
	
	public SortVisualizer() {
		this.sortList = new ArrayList<>();
		this.steps = new ArrayList<>();
		this.stepCountMap = new HashMap<>();
		this.currStep = 1;
		this.currIteration = 0;
		this.algorithm = Algorithms.BUBBLE;
		this.sortOrder = SortOrder.ASCENDING;
	}
	
	/*
	 * 
	 * SERVICE METHODS
	 * 
	 */
	
	/*
	 * For GUI
	 */
	
	public SortOperationResult sort(String rawNumList) {
		if (rawNumList == null)
			return SortOperationResult.FAIL_NULL_PARAM;
		if (this.sortList == null)
			return SortOperationResult.FAIL_NULL_LIST;
		if (this.algorithm == null)
			return SortOperationResult.FAIL_NO_ALGORITHM;
		if (this.sortOrder == null)
			return SortOperationResult.FAIL_NO_SORT_ORDER;
		
		try {
			this.sortList = Arrays.stream(rawNumList.split(DELIMITER))
					.map(String::trim)
					.filter(str -> !str.isBlank())
					.map(Integer::parseInt)
					.map(SortingElement::new)
					.collect(Collectors.toList());
			if (this.sortList.isEmpty())
				return SortOperationResult.FAIL_LIST_EMPTY;
		} catch (NumberFormatException e) {
			return SortOperationResult.FAIL_NOT_NUMERIC;
		}
		
		this.steps = new ArrayList<>();
		this.currStep = 1;
		this.currIteration = 0;
		this.newIteration();
		
		this.algorithm.sort(this);
		
		// Cache max steps per iteration
		this.stepCountMap = this.steps.stream()
				.collect(Collectors.toMap(
						SortingStep::getIterationNum,
						SortingStep::getStepNum,
						Math::max));
		
		return SortOperationResult.SUCCESS;
	}
	
	// Getters
	public Algorithms getAlgorithm() {
		return this.algorithm;
	}
	
	public List<SortingStep> getSteps() {
		return Collections.unmodifiableList(this.steps);
	}
	
	public String getFormatErrorPrompt() {
		return "Make sure input is numeric and separated by a '" + DELIMITER + "'.";
	}
	
	public int getMaxStepsForIter(int iteration) {
		return this.stepCountMap.getOrDefault(iteration, 1);
	}
	
	// Setters
	public void setAlgorithm(Algorithms algorithm) {
		this.algorithm = algorithm;
	}
	
	public void setSortOrder(SortOrder sortOrder) {
		this.sortOrder = sortOrder;
	}
	
	// Generators
	public static String randomInput(String elementCount) {
		Integer converted = parseInput(elementCount);
		if (converted == null)
			return "Invalid input!";
		
		List<String> list = IntStream.range(1, converted + 1)
				.boxed()
				.map(i -> i.toString())
				.collect(Collectors.toList());
		Collections.shuffle(list);
		return String.join(DELIMITER, list);
	}
	
	public static String sortedInput(String elementCount) {
		Integer converted = parseInput(elementCount);
		if (converted == null)
			return "Invalid input!";
		
		List<String> list = IntStream.range(1, converted + 1)
				.boxed()
				.map(i -> i.toString())
				.collect(Collectors.toList());
		return String.join(DELIMITER, list);
	}
	
	public static String reversedInput(String elementCount) {
		Integer converted = parseInput(elementCount);
		if (converted == null)
			return "Invalid input!";
		
		List<String> list = IntStream.range(1, converted + 1)
				.boxed()
				.map(i -> i.toString())
				.collect(Collectors.toList());
		Collections.reverse(list);
		return String.join(DELIMITER, list);
	}
	
	private static Integer parseInput(String input) {
		Integer converted;
		try {
			converted = Integer.parseInt(input);
			if (converted <= 0)
				throw new NumberFormatException();
			return converted;
		} catch (NumberFormatException e) {
			return null;
		}
	}
	
	/*
	 * For Algorithms
	 */
	
	public boolean inOrder(int val1, int val2) {
		return this.sortOrder.inOrder(val1, val2);
	}
	
	public boolean inOrder(SortingElement e1, SortingElement e2) {
		return this.sortOrder.inOrder(e1.getValue(), e2.getValue());
	}
	
	private void resetElementStates() {
		this.sortList.forEach(element -> {
			element.setColor(null);
			element.setLabel(null);
		});
	}
	
	public void newStep() {
		this.steps.add(new SortingStep(
				this.sortList,
				++this.currStep,
				this.currIteration));
		this.resetElementStates();
	}
	
	public void newIteration() {
		this.currStep = 1;
		this.steps.add(new SortingStep(
				this.sortList,
				this.currStep,
				++this.currIteration));
		this.resetElementStates();
	}
	
	public List<SortingElement> getSortList() {
		return this.sortList;
	}
	
	public String getInsertionSortLabel() {
		return this.sortOrder.getInsertionSortLabel();
	}
	
}
