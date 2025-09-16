package com.github.atollysis.sortingvisualizer.sorting.enums;

import java.awt.Color;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.IntStream;

import com.github.atollysis.sortingvisualizer.sorting.SortVisualizer;
import com.github.atollysis.sortingvisualizer.sorting.units.SortingElement;

public enum Algorithms {
	BUBBLE		(Algorithms::sortBubble),
	INSERTION	(Algorithms::sortInsertion),
	SELECTION	(Algorithms::sortSelection),
	MERGE		(Algorithms::sortMerge),
	QUICK		(Algorithms::sortQuick);
	
	/*
	 * PER-ENUM PROPERTIES
	 */
	
	// Field
	private Consumer<SortVisualizer> sorter;
	
	// Constructor
	private Algorithms(Consumer<SortVisualizer> sorter) {
		this.sorter = sorter;
	}
	
	// Service Method
	public void sort(SortVisualizer sortVisualizer) {
		this.sorter.accept(sortVisualizer);
	}
	
	/*
	 * STATIC METHODS AND FIELDS
	 */
	
//	private static Color CLR_DEFAULT = Color.decode("#d5f1f2");
	private static Color CLR_SORTED = Color.decode("#7c77a8");
	private static Color CLR_SELECTED = Color.decode("#fab94b");
	private static Color CLR_SWAP = Color.decode("#fa622a"); // f9fc32 //
	private static Color CLR_HIGHLIGHT = Color.decode("#45ff14");
	
	public static Algorithms get(int index) {
		if (index < 0 || index >= Algorithms.values().length)
			return null;
		return Algorithms.values()[index];
	}
	
	/*
	 * 
	 * SORTING ALGORITHM IMPLEMENTATIONS
	 * 
	 */
	
	/*
	 * BUBBLE SORT
	 */
	
	private static void sortBubble(SortVisualizer sortViz) {
		List<SortingElement> list = sortViz.getSortList();
		
		int swapCount;
		do {
			swapCount = 0;
			for (int index = 0; index < list.size() - 1; index++) {
				// Get elements
				SortingElement e1 = list.get(index);
				SortingElement e2 = list.get(index + 1);
				markComparing(e1, e2);
				sortViz.newStep();
				// Swap if matches
				if (sortViz.inOrder(e1, e2)) {
					swap(list, index, index + 1);
					swapCount++;
					sortViz.newStep();
				}
			}
			sortViz.newIteration();
		} while (swapCount != 0);
		
		list.forEach(Algorithms::markSorted);
		sortViz.newIteration();
	}
	
	/*
	 * INSERTION SORT
	 */
	
	private static void sortInsertion(SortVisualizer sortViz) {
		List<SortingElement> list = sortViz.getSortList();
		
		// First element considered sorted
		markSorted(list, 0, 1);
		sortViz.newIteration();
		
		int currElemIndex;
		for (int index = 1; index < list.size(); index++) {
			markSorted(list, 0, index);
			// Select elements
			currElemIndex = index;
			SortingElement currElement = list.get(currElemIndex);
			SortingElement compElement = list.get(currElemIndex - 1);
			markComparing(currElement, compElement);
			sortViz.newStep();
			markSorted(list, 0, index);
			// Swap elements when not at beginning AND not in order
			while (currElemIndex != 0 && !sortViz.inOrder(currElement, compElement)) {
				swap(list, currElemIndex, currElemIndex - 1);
				sortViz.newStep();
				markSorted(list, 0, index + 1);
				currElemIndex--;
				currElement = list.get(currElemIndex);
				compElement = list.get(Math.max(currElemIndex - 1, 0));
				markComparing(currElement, compElement);
				sortViz.newStep();
				markSorted(list, 0, index + 1);
			}
			sortViz.newIteration();
		}
	}
	
	/*
	 * SELECTION SORT
	 */
	
	private static void sortSelection(SortVisualizer sortViz) {
		List<SortingElement> list = sortViz.getSortList();
		
		int swapIndex = 0;
		for (int index = 0; index < list.size(); index++) {
			// Reset index
			swapIndex = index;
			// Find min/max element
			for (int compIndex = index; compIndex < list.size(); compIndex++) {
				// Get elements
				SortingElement swapElement = list.get(swapIndex);
				SortingElement compElement = list.get(compIndex);
				highlight(swapElement, sortViz.getInsertionSortLabel());
				select(compElement, null);
				markSorted(list, 0, index);
				sortViz.newStep();
				// Compare
				if (sortViz.inOrder(swapElement, compElement)) {
					swapIndex = compIndex;
					highlight(compElement, sortViz.getInsertionSortLabel());
					reset(swapElement);
					markSorted(list, 0, index);
					sortViz.newStep();
				}
			}
			// Swap max with current index
			swap(list, swapIndex, index);
			markSorted(list, 0, index);
			sortViz.newIteration();
		}
		markSorted(list, 0, list.size());
		sortViz.newIteration();
		
	}
	
	/*
	 * MERGE SORT
	 */
	
	private static void sortMerge(SortVisualizer sortViz) {
		List<SortingElement> list = sortViz.getSortList();
		mergeSort(list, 0, list.size(), sortViz);
		markSorted(list, 0, list.size());
		sortViz.newIteration();
	}
	
	private static void mergeSort(
			List<SortingElement> list,
			int begin,
			int endExclusive,
			SortVisualizer sortViz) {
		// Base case - 1 or 0 elements left
		if (endExclusive - begin <= 1)
			return;
		// Sort and get each half
		int middle = (begin + endExclusive) / 2;
		mergeSort(list, begin, middle, sortViz);
		mergeSort(list, middle, endExclusive, sortViz);
		List<SortingElement> leftPart = new LinkedList<>(list.subList(begin, middle));
		List<SortingElement> rightPart = new LinkedList<>(list.subList(middle, endExclusive));
		// Sort list using both halves
		int currIndex = begin;
		while (!leftPart.isEmpty() && !rightPart.isEmpty()) {
			selectAll(list, begin, middle);
			selectAll(list, middle, endExclusive);
			// In a different array so no use in highlighting these ones
			SortingElement e1 = leftPart.getFirst();
			SortingElement e2 = rightPart.getFirst();
			// Place the next element
			if (!sortViz.inOrder(e1, e2)) {
				list.set(currIndex, e1);
				leftPart.removeFirst();
			} else {
				list.set(currIndex, e2);
				rightPart.removeFirst();
			}
			highlight(list.get(currIndex), null);
			sortViz.newStep();
			currIndex++;
		}
		// Add leftover elements, if any
		while (!leftPart.isEmpty()) {
			list.set(currIndex, leftPart.removeFirst());
			highlight(list.get(currIndex), null);
			sortViz.newStep();
			currIndex++;
		}
		while (!rightPart.isEmpty()) {
			list.set(currIndex, rightPart.removeFirst());
			highlight(list.get(currIndex), null);
			sortViz.newStep();
			currIndex++;
		}
		sortViz.newIteration();
	}
	
	/*
	 * QUICK SORT
	 * 
	 * Note: Provided pseudo-code used Lomuto's approach.
	 */
	
	private static void sortQuick(SortVisualizer sortViz) {
		List<SortingElement> list = sortViz.getSortList();
		quickSort(list, 0, list.size(), sortViz);
		markSorted(list, 0, list.size());
		sortViz.newIteration();
	}
	
	private static void quickSort(
			List<SortingElement> list,
			int begin,
			int endExclusive,
			SortVisualizer sortViz) {
		// Base case
		if (endExclusive - begin <= 1)
			return;
		// Get pivot
		int pivotIndex = partition(list, begin, endExclusive, sortViz);
		highlight(list.get(pivotIndex), "PVT");
		markSorted(list, 0, begin);
		sortViz.newIteration();
		// Sort each half
		quickSort(list, begin, pivotIndex, sortViz);
		quickSort(list, pivotIndex + 1, endExclusive, sortViz);
	}
	
	private static int partition(List<SortingElement> list,
			int begin,
			int endExclusive,
			SortVisualizer sortViz) {
		// Variables
		int lastIndex = endExclusive - 1;
		SortingElement pivot = list.get(lastIndex);
		highlight(pivot, "PVT");
		markSorted(list, 0, begin);
		sortViz.newStep();
		int smallerElemsIndex = begin - 1;
		
		// From sublist begin to end - 1 (since pivot is at the last)
		for (int index = begin; index < lastIndex; index++) {
			SortingElement currElement = list.get(index);
			select(currElement, null);
			highlight(pivot, "PVT");
			markSorted(list, 0, begin);
			sortViz.newStep();
			// If smaller than pivot, add to "left side"
			if (!sortViz.inOrder(currElement, pivot)) {
				smallerElemsIndex++;
				swap(list, smallerElemsIndex, index);
				highlight(pivot, "PVT");
				markSorted(list, 0, begin);
				sortViz.newStep();
			}
		}
		
		// Finally, put pivot between small elements and big (untouched) elements
		int pivotIndex = smallerElemsIndex + 1;
		swap(list, pivotIndex, lastIndex);
		highlight(pivot, "PVT");
		markSorted(list, 0, begin);
		sortViz.newStep();
		return pivotIndex;
	}
	
	/*
	 * HELPER METHODS
	 */
	
	private static void markSorted(List<SortingElement> list, int startIndex, int exEndIndex) {
		IntStream.range(startIndex, exEndIndex).forEach(ind -> {
			SortingElement e = list.get(ind);
			e.setColor(CLR_SORTED);
		});
	}
	
	private static void markSorted(SortingElement e) {
		e.setColor(CLR_SORTED);
	}
	
	private static void markComparing(SortingElement e1, SortingElement e2) {
		e1.setColor(CLR_SELECTED);
		e2.setColor(CLR_SELECTED);
	}
	
	private static void select(SortingElement element, String lbl) {
		modify(element, CLR_SELECTED, lbl);
	}
	
	private static void selectAll(List<SortingElement> list, int index1, int index2) {
		IntStream.range(index1, index2).forEach(index -> {
			select(list.get(index), null);
		});
	}
	
	private static void highlight(SortingElement element, String lbl) {
		modify(element, CLR_HIGHLIGHT, lbl);
	}
	
	private static void swap(List<SortingElement> list, int index1, int index2) {
		Collections.swap(list, index1, index2);
		modify(list.get(index1), CLR_SWAP, null);
		modify(list.get(index2), CLR_SWAP, null);
	}
	
	private static void modify(SortingElement element, Color clr, String lbl) {
		element.setColor(clr);
		element.setLabel(lbl);
	}
	
	private static void reset(SortingElement element) {
		element.setColor(null);
		element.setLabel(null);
	}
	
}
