package com.github.atollysis.sortingvisualizer.visualizer;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JPanel;

import com.github.atollysis.sortingvisualizer.sorting.units.SortingElement;

public class ElementBar extends ElementUnit {

	/*
	 * FIELDS
	 */
	
	private static final long serialVersionUID = 1L;
	private static final Map<Integer, Integer> HEIGHT_MAP = new HashMap<>();
	private static final Map<Integer, Integer> BAR_SPACING_MAP = Map.ofEntries(
			Map.entry(10, 2),
			Map.entry(30, 3),
			Map.entry(50, 5),
			Map.entry(100, 10)
			);
	
	private static final int LABEL_ABBR_RENDER_THRESHOLD = 35;
	private static final int LABEL_RENDER_THRESHOLD = 50;
	private static boolean render_labels = true;
	// Invert for relative width, e.g., space = 1/2 bar width
	private static int bar_space_width = 2;
	private static int total_elements;
	private static int max_value;
	private static Dimension total_dims;
	private static int bar_width;
	// Components - others are in ElementUnit
	private JPanel pnl_block;
	
	/*
	 * CONSTRUCTOR
	 */
	
	public ElementBar(SortingElement element) {
		super(element);
		// Guard
		if (fieldsUninitialized()) {
		    throw new IllegalStateException(String.format(
		    		"Static fields have not been initialized:\n" + 
		    		"total_elements = %d\n" +
		    		"max_value = %d\n" +
		    		"total_dims = %s\n",
		    		total_elements,
		    		max_value,
		    		total_dims.toString()));
		}
		setupComponents();
		setupLayout();
	}
	
	@Override
	protected void setupComponents() {
		this.setOpaque(false);
		// Label, e.g., "MAX"
		this.lbl_label.setFont(FONT_DESC);
		lbl_label.setForeground(Color.WHITE);
		String text = (this.element.getLabel() == null)
				? " "
				: this.element.getLabel();
		// Render first char if over threshold
		if (!text.isBlank() && total_elements >= LABEL_ABBR_RENDER_THRESHOLD)
			text = Character.toString(text.charAt(0));
		lbl_label.setText(text);
		// Bar
		int barHeight = HEIGHT_MAP.computeIfAbsent(this.element.getValue(), val -> {
			return (int) ((val / (double) max_value) * total_dims.height);
		});
		
		this.pnl_block = new JPanel();
		pnl_block.setOpaque(true);
		pnl_block.setBackground((this.element.getColor() == null)
				? CLR_DEFAULT
				: this.element.getColor());
		pnl_block.setMinimumSize(new Dimension(bar_width, barHeight));
		pnl_block.setPreferredSize(new Dimension(bar_width, barHeight));
	}
	
	@Override
	protected void setupLayout() {
		this.setLayout(new GridBagLayout());
		this.add(pnl_block, blockConstraint());
		if (render_labels && total_elements <= LABEL_RENDER_THRESHOLD)
			this.add(lbl_label, labelConstraint());
	}
	
	/*
	 * SERVICE
	 */
	
	private static boolean fieldsUninitialized() {
		return total_elements <= 0
			|| max_value <= 0
			|| total_dims == null;
	}
	
	private static void calculateBarWidthAndResetArray() {
		if (fieldsUninitialized())
			return;
		
		bar_width = (int) ((total_dims.width)
				/ (total_elements + ((total_elements - 1.0) / (double) bar_space_width)));
		HEIGHT_MAP.clear();
	}
	
	private static GridBagConstraints labelConstraint() {
		GridBagConstraints c = new GridBagConstraints();
		c.gridx = 0;
		c.gridy = 2;
		return c;
	}
	
	private static GridBagConstraints blockConstraint() {
		GridBagConstraints c = new GridBagConstraints();
		c.gridx = 0;
		c.gridy = 1;
		c.weightx = 1;
		c.anchor = GridBagConstraints.PAGE_END;
		return c;
	}
	
	/*
	 * SETTERS
	 */
	
	public static void setTotalElements(int newTotal) {
		total_elements = newTotal;
		// Set space width as well
		bar_space_width = 0;
		for (Integer threshold : BAR_SPACING_MAP.keySet()) {
			if (total_elements <= threshold) {
				bar_space_width = BAR_SPACING_MAP.get(threshold);
				break;
			}
		}
		if (bar_space_width == 0)
			bar_space_width = 100;
		calculateBarWidthAndResetArray();
	}
	
	public static void setMaxValue(int maxValue) {
		max_value = maxValue;
		calculateBarWidthAndResetArray();
	}
	
	public static void setTotalDims(Dimension newDims) {
		total_dims = newDims;
		calculateBarWidthAndResetArray();
	}
	
	public static void setRenderLabels(boolean render) {
		render_labels = render;
	}

}
