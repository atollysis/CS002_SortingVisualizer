package com.github.atollysis.sortingvisualizer.sorting.units;

import java.util.List;
import java.util.Objects;

public class SortingStep {
	
	/*
	 * FIELDS
	 */
	
	private final List<SortingElement> elements;
	private final int stepNum;
	private final int iterationNum;
	
	/*
	 * CONSTRUCTOR
	 */
	
	public SortingStep(List<SortingElement> snapshot, int stepNum, int iterationNum) {
		this.elements = snapshot.stream() // deep copy
				.map(SortingElement::new)
				.toList();
		this.stepNum = stepNum;
		this.iterationNum = iterationNum;
	}
	
	/*
	 * GETTERS
	 */
	
	public List<SortingElement> getElements() {
		return this.elements;
	}
	
	public Integer getStepNum() {
		return this.stepNum;
	}
	
	public Integer getIterationNum() {
		return this.iterationNum;
	}

	/*
	 * OVERRIDDEN METHODS
	 */
	
	@Override
	public int hashCode() {
		return Objects.hash(this.iterationNum, this.stepNum);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (this.getClass() != obj.getClass())
			return false;
		
		SortingStep other = (SortingStep) obj;
		return this.iterationNum == other.iterationNum
			&& this.stepNum == other.stepNum;
	}
	
}
