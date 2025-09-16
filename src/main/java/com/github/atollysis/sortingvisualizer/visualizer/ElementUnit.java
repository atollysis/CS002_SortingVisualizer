package com.github.atollysis.sortingvisualizer.visualizer;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import com.github.atollysis.sortingvisualizer.gui.SystemPanel;
import com.github.atollysis.sortingvisualizer.sorting.units.SortingElement;

public abstract class ElementUnit extends JPanel {
	
	/*
	 * FIELDS
	 */
	
	private static final long serialVersionUID = 1L;
	
	protected static final Color CLR_DEFAULT = Color.decode("#d5f1f2");
	protected static final int DEFAULT_WIDTH = 75;
	protected static final Dimension DEFAULT_DIMS = new Dimension(DEFAULT_WIDTH, DEFAULT_WIDTH);
	protected static final Font FONT_BLOCK = SystemPanel.getElementBlockFont().deriveFont(20f);
	protected static final Font FONT_DESC = FONT_BLOCK.deriveFont(15f);
	
	protected final SortingElement element;
	// Components
	protected JLabel lbl_block;
	protected JLabel lbl_label;
	
	/*
	 * CONSTRUCTOR
	 */
	
	public ElementUnit(SortingElement element) {
		this.element = element;
		this.lbl_block = new JLabel();
		this.lbl_label = new JLabel();
	}
	
	protected void setupComponents() {
		this.setOpaque(false);
		
		lbl_block.setText(element.getValue().toString());
		lbl_block.setPreferredSize(DEFAULT_DIMS);
		
		lbl_block.setFont(FONT_BLOCK);
		lbl_block.setHorizontalTextPosition(SwingConstants.CENTER);
		lbl_block.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_block.setAlignmentX(CENTER_ALIGNMENT);
		lbl_block.setAlignmentY(CENTER_ALIGNMENT);
		
		lbl_block.setOpaque(true);
		Color c = element.getColor() == null ? CLR_DEFAULT : element.getColor();
		lbl_block.setBackground(c);
		
		lbl_label.setText(element.getLabel() == null ? "" : element.getLabel());;
		lbl_label.setFont(FONT_DESC);
	};
	protected abstract void setupLayout();
	
	/*
	 * LAYOUT METHODS
	 */
	
	protected static GridBagConstraints blockValueConstraints() {
		GridBagConstraints c = new GridBagConstraints();
		c.gridx = 0;
		c.gridy = 0;
		c.weightx = 1;
		c.weighty = 1;
		c.anchor = GridBagConstraints.CENTER;
		return c;
	}
	
	protected static GridBagConstraints blockLabelConstraints() {
		GridBagConstraints c = new GridBagConstraints();
		c.gridx = 0;
		c.gridy = 1;
		c.anchor = GridBagConstraints.CENTER;
		return c;
	}
	
}
