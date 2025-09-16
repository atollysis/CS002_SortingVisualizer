package com.github.atollysis.sortingvisualizer.visualizer;

import javax.swing.Timer;

import com.github.atollysis.sortingvisualizer.gui.panels.ButtonType;
import com.github.atollysis.sortingvisualizer.gui.panels.ControlsPanel;
import com.github.atollysis.sortingvisualizer.gui.panels.VizPanel;
import com.github.atollysis.sortingvisualizer.sorting.SortVisualizer;
import com.github.atollysis.sortingvisualizer.sorting.units.SortingStep;

public class VizManager {

	/*
	 * FIELDS
	 */
	private static final int MIN_MS = 1;
	private static final int MAX_MS = 60000;
	private static final int DEFAULT_MS = 100;
	private int delay = DEFAULT_MS;
	
	private final SortVisualizer sortViz;
	private Integer currStep = 1;
	private Integer currIter = 0;
	private Integer maxStep = 1;
	private Integer maxIter = 0;
	
	private String currIdentifier = "01";
	private Timer timer = new Timer(DEFAULT_MS, e -> this.nextStep());
	
	private VizPanel vizPanel;
	private ControlsPanel controlsPanel; 
	
	/*
	 * CONSTRUCTOR
	 */
	
	public VizManager(SortVisualizer sortViz) {
		this.sortViz = sortViz;
	}
	
	/*
	 * SERVICE METHODS
	 */
	
	/**
	 * For use by {@code CardLayout}. The iteration number comes before
	 * the step number, e.g., Iteration 4 Step 2 = {@code "42"}
	 * @return	String of the iteration and step numbers, concatenated
	 */
	public static String buildIdentifier(SortingStep step) {
		return String.format(
				"%s-%s",
				step.getIterationNum(),
				step.getStepNum());
	}
	
	public void updateIdentifier() {
		this.currIdentifier = String.format(
				"%s-%s",
				this.currIter.toString(),
				this.currStep.toString());
	}
	
	// Controls
	// TODO: find a way to stop the timer (if running) once user presses a control button
	
	public void startVisualization() {
		this.updateMaxCounts();
		this.updateVizPanel();
		this.updateButtonsAndCounts();
	}
	
	public void updateVizPanel() {
		if (this.vizPanel == null)
			return;
		ElementBar.setRenderLabels(sortHasLabels());
		this.vizPanel.newVisualization(this.sortViz.getSteps());
		this.controlsPanel.enable(ButtonType.ANIM);
		// Reset
		this.currIter = 1;
		this.currStep = 1;
		this.updateIdentifier();
		this.vizPanel.changePanel(currIdentifier);
		this.updateButtonsAndCounts();
	}
	
	private boolean sortHasLabels() {
		return this.sortViz.getSteps().stream()
				.flatMap(step -> step.getElements().stream())
				.anyMatch(element -> element.getLabel() != null);
	}
	
	public void nextStep() {
		if (this.vizPanel == null)
			return;
		
		this.currStep++;
		this.updateIdentifier();
		if (this.vizPanel.containsStepPanel(this.currIdentifier))
			this.vizPanel.changePanel(this.currIdentifier);
		else
			nextIter();
		this.updateButtonsAndCounts();
	}
	
	public void prevStep() {
		if (this.vizPanel == null)
			return;
		
		this.currStep--;
		this.updateIdentifier();
		if (this.currStep > 0)
			this.vizPanel.changePanel(this.currIdentifier);
		else
			prevIter();
		this.updateButtonsAndCounts();
	}
	
	public void nextIter() {
		if (this.vizPanel == null)
			return;
		
		int prevStep = this.currStep;
		this.currStep = 1;
		this.currIter++;
		this.updateIdentifier();
		if (this.vizPanel.containsStepPanel(this.currIdentifier))
			this.vizPanel.changePanel(this.currIdentifier);
		else { // next iteration doesn't exist = we're at the end
			toggleAnim(); // only reachable using timer
			this.currStep = prevStep - 1; // since it was ++'d before
			this.currIter--;
			this.updateIdentifier();
		}
		this.updateButtonsAndCounts();	
	}
	
	public void prevIter() {
		if (this.vizPanel == null)
			return;
		
		this.currIter--;
		this.currStep = this.sortViz.getMaxStepsForIter(this.currIter);
		this.updateIdentifier();
		if (this.vizPanel.containsStepPanel(this.currIdentifier))
			this.vizPanel.changePanel(this.currIdentifier);
		else
			throw new IllegalStateException("Start of iteration list reached.");
		this.updateButtonsAndCounts();
	}
	
	public void toEnd() {
		if (this.vizPanel == null)
			return;
		
		SortingStep finalStep = this.sortViz.getSteps().getLast();
		this.currIter = finalStep.getIterationNum();
		this.currStep = finalStep.getStepNum();
		this.currIdentifier = buildIdentifier(finalStep);
		this.vizPanel.changePanel(this.currIdentifier);
		this.updateButtonsAndCounts();
	}
	
	public void toStart() {
		if (this.vizPanel == null)
			return;
		
		SortingStep firstStep = this.sortViz.getSteps().getFirst();
		this.currIter = firstStep.getIterationNum();
		this.currStep = firstStep.getStepNum();
		this.currIdentifier = buildIdentifier(firstStep);
		this.vizPanel.changePanel(this.currIdentifier);
		this.updateButtonsAndCounts();
	}
	
	public void toggleAnim() {
		if (this.timer.isRunning())
			this.timer.stop();
		else
			this.timer.start();
		this.controlsPanel.changeAnimButton(this.timer.isRunning());
	}
	
	public void updateButtonsAndCounts() {
		if (this.controlsPanel == null)
			return;
		
		if (atBeginning()) {
			this.controlsPanel.disable(ButtonType.PREV_ITER);
			this.controlsPanel.disable(ButtonType.TO_START);
		}
		else {
			this.controlsPanel.enable(ButtonType.PREV_ITER);
			this.controlsPanel.enable(ButtonType.TO_START);
		}
		
		if (atVeryBeginning())
			this.controlsPanel.disable(ButtonType.PREV_STEP);
		else
			this.controlsPanel.enable(ButtonType.PREV_STEP);
		
		if (atEnd()) {
			this.controlsPanel.disable(ButtonType.NEXT_ITER);
			this.controlsPanel.disable(ButtonType.TO_END);
		}
		else {
			this.controlsPanel.enable(ButtonType.NEXT_ITER);
			this.controlsPanel.enable(ButtonType.TO_END);
		}
		
		if (atVeryEnd())
			this.controlsPanel.disable(ButtonType.NEXT_STEP);
		else
			this.controlsPanel.enable(ButtonType.NEXT_STEP);
		
		this.controlsPanel.setIterCount(this.currIter.toString());
		this.controlsPanel.setStepCount(this.currStep.toString());
	}
	
	public void updateMaxCounts() {
		this.maxIter = this.sortViz.getSteps().getLast().getIterationNum();
		this.maxStep = this.sortViz.getSteps().getLast().getStepNum();
	}
	
	public void changeToLoadingScreen() {
		this.vizPanel.changeToLoadingScreen();
	}
	
	public void changeToEmptyScreen() {
		this.vizPanel.changeToEmptyScreen();
	}
	
	public void changeToPromptScreen() {
		this.vizPanel.changeToPromptScreen();
	}
	
	public void changeToFirstStep() {
		this.vizPanel.changeToFirstStep();
	}
	
	/*
	 * SUPPORT
	 */
	
	private boolean atBeginning() {
		return this.currIter <= 1;
	}
	
	private boolean atVeryBeginning() {
		return atBeginning() && this.currStep <= 1;
	}
	
	private boolean atEnd() {
		return this.currIter >= this.maxIter;
	}
	
	private boolean atVeryEnd() {
		return atEnd() && this.currStep >= this.maxStep;
	}
	
	/*
	 * GETTERS
	 */
	
	public static int getDefaultDelay() {
		return DEFAULT_MS;
	}
	
	public int getDelay() {
		return this.delay;
	}
	
	/*
	 * SETTERS
	 */
	
	public void setVizPanel(VizPanel panel) {
		this.vizPanel = panel;
	}
	
	public void setControlsPanel(ControlsPanel panel) {
		this.controlsPanel = panel;
	}
	
	public void setAlgName(String name) {
		this.controlsPanel.setAlgName(name);
	}
	
	public void setDelay(String delay) {
		int parsed;
		try {
			parsed = Integer.parseInt(delay);
		} catch (NumberFormatException e) {
			parsed = -1;
		}
		if (parsed > MAX_MS || parsed < MIN_MS)
			this.delay = DEFAULT_MS;
		else
			this.delay = parsed;
		
		this.timer.setDelay(this.delay);
	}
	
	public void setPrompt(String txt) {
		this.vizPanel.setPrompt(txt);
	}
	
}
