package com.github.atollysis.sortingvisualizer.sorting.units;

import java.awt.Color;
import java.util.Objects;

public class SortingElement {
	
	/*
	 * FIELDS
	 */
	
	private Integer value;
	private String label;
	private Color color;
	
	/*
	 * CONSTRUCTORS
	 */
	
	// TODO: check if some specific constructors only get used lmao
	
	public SortingElement(Integer value) {
		this(value, null, null);
	}
	
	public SortingElement(Integer value, String label) {
		this(value, label, null);
	}
	
	public SortingElement(Integer value, String label, Color color) {
		this.value = value;
		this.label = label;
		this.color = color;
	}
	
	public SortingElement(SortingElement other) {
		this.value = other.value;
		this.label = other.label;
		this.color = other.color;
	}
	
	/*
	 * GETTERS
	 */
	
	public Integer getValue() {
		return this.value;
	}
	
	public String getLabel() {
		return this.label;
	}
	
	public Color getColor() {
		return this.color;
	}
	
	/*
	 * SETTERS
	 */
	
	public void setValue(Integer value) {
		this.value = value;
	}
	
	public void setLabel(String label) {
		this.label = label;
	}
	
	public void setColor(Color color) {
		this.color = color;
	}

	/*
	 * OVERRIDDEN METHODS
	 */
	
	@Override
	public int hashCode() {
		return Objects.hash(this.color, this.label, this.value);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (this.getClass() != obj.getClass())
			return false;
		
		SortingElement other = (SortingElement) obj;
		return this.color.equals(other.color)
			&& this.label.equals(other.label)
			&& this.value.equals(other.value);
	}
	
}
