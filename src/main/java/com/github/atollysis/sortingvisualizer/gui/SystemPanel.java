package com.github.atollysis.sortingvisualizer.gui;

import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JLabel;
import javax.swing.JPanel;

import com.github.atollysis.sortingvisualizer.runners.MainRunner;
import com.github.atollysis.sortingvisualizer.sorting.SortingManager;
import com.github.atollysis.sortingvisualizer.visualizer.VizManager;

public abstract class SystemPanel extends JPanel {

	/*
	 * FIELDS
	 */
	private static final long serialVersionUID = 1L;
	private static final Insets DEFAULT_INSETS = new Insets(5, 5, 5, 5);
	
	protected static final Font FONT_TITLE		= new Font("Monospaced", Font.BOLD,  20);
	protected static final Font FONT_BODY		= new Font("Monospaced", Font.PLAIN, 14);
	protected static final Font FONT_BODY_BOLD	= new Font("Monospaced", Font.BOLD,  14);
	
	protected final SortingManager sortingManager;
	protected final VizManager vizManager;
	
	/*
	 * CONSTRUCTOR
	 */
	
	public SystemPanel(MainRunner runner) {
		this.sortingManager = runner.getSortingManager();
		this.vizManager = runner.getVizManager();
	}
	
	/*
	 * ABSTRACT METHODS
	 */
	
	protected abstract void setupComponents();
	protected abstract void setupLayout();
	protected abstract void setupInteractions();
	
	/*
	 * SELECT GETTERS
	 */
	
	public static Font getElementBlockFont() {
		return FONT_BODY_BOLD;
	}
	
	/*
	 * LAYOUT METHODS
	 */
	
	// GridBagConstraints
	
	protected static GridBagConstraints newDefaultConstraints(int x, int y) {
		GridBagConstraints c = new GridBagConstraints();
		c.gridx = x;
		c.gridy = y;
		c.insets = DEFAULT_INSETS;
		return c;
	}
	
	protected static GridBagConstraints newRowWrapperConstraints(int x, int y) {
		GridBagConstraints c = new GridBagConstraints();
		c.gridx = x;
		c.gridy = y;
		c.weightx = 1;
		c.fill = GridBagConstraints.HORIZONTAL;
		return c;
	}
	
	protected static GridBagConstraints newCenteredLabelConstraints(int x, int y) {
		GridBagConstraints c = new GridBagConstraints();
		c.gridx = x;
		c.gridy = y;
		c.anchor = GridBagConstraints.LINE_END;
		c.insets = DEFAULT_INSETS;
		return c;
	}
	
	protected static GridBagConstraints newLeftLabelConstraints(int x, int y) {
		GridBagConstraints c = newCenteredLabelConstraints(x, y);
		c.weightx = 1;
		c.anchor = GridBagConstraints.LINE_START;
		return c;
	}
	
	protected static GridBagConstraints newRightLabelConstraints(int x, int y) {
		GridBagConstraints c = newCenteredLabelConstraints(x, y);
		c.weightx = 1;
		c.anchor = GridBagConstraints.LINE_END;
		return c;
	}
	
	protected static GridBagConstraints newGrowingConstraints(int x, int y) {
		GridBagConstraints c = new GridBagConstraints();
		c.gridx = x;
		c.gridy = y;
		c.weightx = 1;
		c.fill = GridBagConstraints.HORIZONTAL;
		c.insets = DEFAULT_INSETS;
		return c;
	}
	
	// Components
	
	protected static JPanel newRowGridBagWrapper() {
		JPanel pnl = new JPanel();
		pnl.setLayout(new GridBagLayout());
		return pnl;
	}
	
	protected static JLabel newTitleLabel(String text) {
		JLabel lbl = new JLabel(text);
		lbl.setFont(FONT_TITLE);
		return lbl;
	}
	
	protected static JLabel newLabelBold(String text) {
		JLabel lbl = new JLabel(text);
		lbl.setFont(FONT_BODY_BOLD);
		return lbl;
	}
	
	protected static JLabel newLabel(String text) {
		JLabel lbl = new JLabel(text);
		lbl.setFont(FONT_BODY);
		return lbl;
	}
	
}
