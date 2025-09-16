package com.github.atollysis.sortingvisualizer.gui.panels;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.swing.JLabel;
import javax.swing.JPanel;

import com.github.atollysis.sortingvisualizer.gui.SystemPanel;
import com.github.atollysis.sortingvisualizer.runners.MainRunner;
import com.github.atollysis.sortingvisualizer.sorting.units.SortingElement;
import com.github.atollysis.sortingvisualizer.sorting.units.SortingStep;
import com.github.atollysis.sortingvisualizer.visualizer.ElementBar;
import com.github.atollysis.sortingvisualizer.visualizer.SortingStepPanel;

public class VizPanel extends SystemPanel {
	
	/*
	 * FIELDS
	 */
	
	private static final long serialVersionUID = 1L;
	private static final Dimension MIN_DIMS = new Dimension(200, 200);
	private static final String PNL_LOADING_ID = "LOADING";
	private static final String PNL_EMPTY_ID = "EMPTY";
	private static final String PNL_PROMPT_ID = "PROMPT";
	
	private static final int BAR_THRESHOLD = 15;
	private static final Dimension BAR_DIMS = new Dimension(1500, 400);
	
	private CardLayout layout = new CardLayout();
	private JPanel pnl_loading;
	private JPanel pnl_empty;
	private JPanel pnl_prompt;
	private JLabel lbl_prompt;
	private Map<String, SortingStepPanel> stepPanels;
	
	/*
	 * CONSTRUCTOR
	 */

	public VizPanel(MainRunner runner) {
		super(runner);
		this.setupComponents();
		this.setupLayout();
		this.setupInteractions();
		this.changeToPromptScreen();;
	}

	@Override
	protected void setupComponents() {
		this.pnl_loading = newPanel();
		this.pnl_empty = newPanel();
		this.pnl_prompt = newPanel();
//		pnl_loading.add(lbl_loading);
//		pnl_loading.setBackground(Color.BLACK);
//		pnl_loading.setPreferredSize(MIN_DIMS);
		
//		this.pnl_empty.add(lbl_prompt);
//		pnl_empty.setBackground(Color.BLACK);
//		pnl_empty.setPreferredSize(MIN_DIMS);
	}
	
	private static JPanel newPanel() {
		JPanel p = new JPanel();
		p.setBackground(Color.BLACK);
		p.setPreferredSize(MIN_DIMS);
		return p;
	}
	
	protected static JLabel newLabel(String txt) {
		JLabel l = new JLabel(txt);
		l.setForeground(Color.WHITE);
		l.setFont(SystemPanel.getElementBlockFont().deriveFont(20f));
		return l;
	}

	@Override
	protected void setupLayout() {
		this.setLayout(layout);
		this.setBackground(Color.BLACK);
		this.setMinimumSize(MIN_DIMS);
		
		this.pnl_empty.setLayout(new GridBagLayout());
		pnl_empty.add(newLabel(" "), promptConstraints());
		
		this.lbl_prompt = newLabel("Welcome! Please use the inputs above.");
		this.pnl_prompt.setLayout(new GridBagLayout());
		pnl_prompt.add(lbl_prompt, promptConstraints());
		
		this.pnl_loading.setLayout(new GridBagLayout());
		pnl_loading.add(newLabel("Sorting! Please wait..."), promptConstraints());
		
		this.add(pnl_empty, PNL_EMPTY_ID);
		this.add(pnl_loading, PNL_LOADING_ID);
		this.add(pnl_prompt, PNL_PROMPT_ID);
	}
	
	private GridBagConstraints promptConstraints() {
		GridBagConstraints c = new GridBagConstraints();
		c.anchor = GridBagConstraints.CENTER;
		return c;
	}

	@Override
	protected void setupInteractions() {
		// Empty, use setters below
	}
	
	/*
	 * SERVICE METHODS
	 */
	
	public static int getBarThreshold() {
		return BAR_THRESHOLD;
	}
	
	public void newVisualization(List<SortingStep> steps) {
		// Bar Element setup
		SortingStep firstStep = steps.getFirst();
		ElementBar.setTotalElements(firstStep.getElements().size());
		ElementBar.setMaxValue(firstStep.getElements().stream()
				.map(SortingElement::getValue)
				.max(Integer::compare)
				.orElse(0)); // Invalid
		ElementBar.setTotalDims(BAR_DIMS);
		// Make components
		this.stepPanels = steps.stream()
				.map(SortingStepPanel::new)
				.collect(Collectors.toMap(
						SortingStepPanel::getIdentifier,
						Function.identity()));
		// Add to self
		this.stepPanels.forEach((identifier, panel) -> {
			this.add(panel, identifier);
		});
	}
	
	// Panel checks
	
	public boolean containsStepPanel(String identifier) {
		return this.stepPanels.containsKey(identifier);
	}
	
	public boolean hasNoPanels() {
		return this.stepPanels.isEmpty();
	}
	
	// Panel changing
	
	public void changePanel(String identifier) {
//		System.out.println("Changing panel to " + identifier + "!");
		this.layout.show(this, identifier);
		this.revalidate();
		this.repaint();
	}
	
	public void changeToFirstStep() {
		this.changePanel("1-1");
	}
	
	public void changeToLoadingScreen() {
		this.changePanel(PNL_LOADING_ID);
	}
	
	public void changeToPromptScreen() {
		this.changePanel(PNL_PROMPT_ID);
	}
	
	public void changeToEmptyScreen() {
		this.changePanel(PNL_EMPTY_ID);
	}
	
	// Prompt
	
	public void setPrompt(String txt) {
		this.lbl_prompt.setText(txt);
	}

}
