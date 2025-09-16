package com.github.atollysis.sortingvisualizer.visualizer;

import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

import javax.swing.BorderFactory;
import javax.swing.JPanel;

import com.github.atollysis.sortingvisualizer.sorting.units.SortingStep;

public class SortingStepPanel extends JPanel {

	/*
	 * FIELDS
	 */
	
	private static final long serialVersionUID = 1L;
	
	private final SortingStep step;
	private final String identifier;
	private final List<ElementUnit> blocks = new ArrayList<>();

	/*
	 * CONSTRUCTOR
	 */
	
	public SortingStepPanel(SortingStep step) {
		this.step = step;
		this.identifier = VizManager.buildIdentifier(step);
		this.setupComponents();
		this.setupLayout();
	}
	
	private void setupComponents() {
		this.setBackground(Color.BLACK);
		
		this.step.getElements().forEach(element -> {
//			ElementUnit block = (this.step.getElements().size() <= VizPanel.getBarThreshold())
//					? new ElementBlock(element)
//					: new ElementBar(element);
			ElementUnit block = new ElementBar(element);
			this.blocks.add(block);
		});
	}
	
	private void setupLayout() {
		this.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
		this.setLayout(new GridBagLayout());
		IntStream.range(0, this.blocks.size()).forEach(index -> {
			this.add(this.blocks.get(index), elementConstraints(index, 0));
		});
			
	}
	
	/*
	 * HELPERS
	 */
	
	private GridBagConstraints elementConstraints(int x, int y) {
		GridBagConstraints c = new GridBagConstraints();
		c.gridx = x;
		c.gridy = y;
		c.weightx = 1;
		c.weighty = 1;
		c.anchor = GridBagConstraints.PAGE_END;
		return c;
	}
	
	/*
	 * GETTERS
	 */
	
	public String getIdentifier() {
		return this.identifier;
	}
	
}
