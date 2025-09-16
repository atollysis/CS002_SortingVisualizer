package com.github.atollysis.sortingvisualizer.sorting;

import java.util.List;

import com.github.atollysis.sortingvisualizer.sorting.enums.Algorithms;
import com.github.atollysis.sortingvisualizer.sorting.enums.SortOrder;
import com.github.atollysis.sortingvisualizer.sorting.units.SortingStep;

public class SortingManager {

	/*
	 * FIELDS
	 */
	
	private final SortVisualizer sortViz;
	
	/*
	 * CONSTRUCTOR
	 */
	
	public SortingManager(SortVisualizer sortViz) {
		this.sortViz = sortViz;
	}
	
	/*
	 * SERVICE METHODS
	 * Mostly to encapsulate the relevant methods.
	 */
	
	public Algorithms getAlgorithm() {
		return this.sortViz.getAlgorithm();
	}
	
	public void setAlgorithm(Algorithms algorithm) {
		this.sortViz.setAlgorithm(algorithm);
	}
	
	public void setSortOrder(SortOrder sortOrder) {
		this.sortViz.setSortOrder(sortOrder);
	}
	
	public SortOperationResult sort(String rawNumList) {
		return this.sortViz.sort(rawNumList);
	}
	
	public List<SortingStep> getSteps() {
		return this.sortViz.getSteps();
	}
	
	public String getFormatErrorPrompt() {
		return this.sortViz.getFormatErrorPrompt();
	}
}
