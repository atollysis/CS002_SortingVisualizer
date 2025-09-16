package com.github.atollysis.sortingvisualizer.sorting.enums;

import java.util.function.BiPredicate;

public enum SortOrder {
	ASCENDING((e1, e2) -> e1 > e2),
	DESCENDING((e1, e2) -> e1 < e2);
	
	public static SortOrder get(int index) {
		if (index < 0 || index >= SortOrder.values().length)
			return null;
		return SortOrder.values()[index];
	}
	
	/*
	 * PER-ENUM
	 */
	
	// Field
	private BiPredicate<Integer, Integer> comparer;
	
	// Constructor
	private SortOrder(BiPredicate<Integer, Integer> comparer) {
		this.comparer = comparer;
	}
	
	// Methods
	public boolean inOrder(int val1, int val2) {
		return this.comparer.test(val1, val2);
	}
	
	public String getInsertionSortLabel() {
		if (this == ASCENDING)
			return "MIN";
		if (this == DESCENDING)
			return "MAX";
		return "?";
	}
	
}
