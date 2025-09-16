package com.github.atollysis.sortingvisualizer.gui.panels;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingWorker;

import com.github.atollysis.sortingvisualizer.gui.SystemPanel;
import com.github.atollysis.sortingvisualizer.runners.MainRunner;
import com.github.atollysis.sortingvisualizer.sorting.SortOperationResult;
import com.github.atollysis.sortingvisualizer.sorting.SortVisualizer;
import com.github.atollysis.sortingvisualizer.sorting.enums.Algorithms;
import com.github.atollysis.sortingvisualizer.sorting.enums.SortOrder;

public class InputPanel extends SystemPanel {

	/*
	 * FIELDS
	 */
	
	private static final long serialVersionUID = 1L;
	private MainRunner runner;
	
	// Components
	private JTextField	fld_input = new JTextField();
//	private JTextField	fld_speed = new JTextField();
	private JTextField	fld_randNumCount = new JTextField();
	private JComboBox<Algorithms>	cmb_algos = new JComboBox<>(Algorithms.values());
	private JComboBox<SortOrder>	cmb_order = new JComboBox<>(SortOrder.values());
	private JButton		btn_sort  	= new JButton("Sort");
	private JButton		btn_rand	= new JButton("Random");
	private JButton		btn_sorted	= new JButton("Sorted");
	private JButton		btn_reverse	= new JButton("Reverse");
	
	/*
	 * CONSTRUCTOR
	 */
	
	public InputPanel(MainRunner runner) {
		super(runner);
		this.runner = runner;
		this.setupComponents();
		this.setupLayout();
		this.setupInteractions();
	}

	@Override
	protected void setupComponents() {
		this.fld_input.setFont(FONT_BODY);
		this.fld_randNumCount.setFont(FONT_BODY);
		fld_randNumCount.setHorizontalAlignment(JTextField.TRAILING);
		
		this.cmb_algos.setFont(FONT_BODY);
		cmb_algos.setBackground(Color.WHITE);
		cmb_algos.setSelectedIndex(0);
		this.cmb_order.setFont(FONT_BODY);
		cmb_order.setBackground(Color.WHITE);
		cmb_order.setSelectedIndex(0);
		
		this.btn_sort.setFont(FONT_BODY);
		this.btn_rand.setFont(FONT_BODY);
		this.btn_sorted.setFont(FONT_BODY);
		this.btn_reverse.setFont(FONT_BODY);
	}

	@Override
	protected void setupLayout() {
		this.setLayout(new GridBagLayout());
		this.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
		
		JPanel wrapper_row1 = newRowGridBagWrapper();
		wrapper_row1.add(newTitleLabel("SORT VISUALIZER"), newLeftLabelConstraints(0, 0));
		wrapper_row1.add(newLabel("By Kurt / atollysis"), newRightLabelConstraints(1, 0));
		this.add(wrapper_row1, newRowWrapperConstraints(0, 0));
		
		JPanel wrapper_row2 = newRowGridBagWrapper();
		wrapper_row2.add(newLabel("Input"),			newDefaultConstraints(0, 0));
		GridBagConstraints fldConstraints =			newGrowingConstraints(1, 0);
		fldConstraints.weightx = 3;
		wrapper_row2.add(this.fld_input,			fldConstraints);
		wrapper_row2.add(newLabel("OR Generate"),	newDefaultConstraints(2, 0));
		wrapper_row2.add(this.fld_randNumCount,		newGrowingConstraints(3, 0));
		wrapper_row2.add(newLabel("numbers"),		newDefaultConstraints(4, 0));
		wrapper_row2.add(this.btn_rand,				newDefaultConstraints(5, 0));
		wrapper_row2.add(this.btn_sorted,			newDefaultConstraints(6, 0));
		wrapper_row2.add(this.btn_reverse,			newDefaultConstraints(7, 0));
		this.add(wrapper_row2, newRowWrapperConstraints(0, 1));
		
		JPanel wrapper_row3 = newRowGridBagWrapper();
		wrapper_row3.setPreferredSize(new Dimension(900, 60));
		wrapper_row3.add(this.cmb_algos,    newDefaultConstraints(0, 0));
		wrapper_row3.add(this.cmb_order,    newDefaultConstraints(1, 0));
		wrapper_row3.add(this.btn_sort,     newDefaultConstraints(2, 0));
		this.add(wrapper_row3, newRowWrapperConstraints(0, 2));
	}

	@Override
	protected void setupInteractions() {
		// Fields (Enter pressed)
		this.fld_input.addActionListener(e -> this.btn_sort.doClick());
		
		this.fld_randNumCount.addActionListener(e -> {
			this.btn_rand.doClick();
		});
		
		// Combo boxes (item selected)
		this.cmb_algos.addActionListener(e -> {
			int index = this.cmb_algos.getSelectedIndex();
			this.sortingManager.setAlgorithm(Algorithms.get(index));
		});
		
		this.cmb_order.addActionListener(e -> {
			int index = this.cmb_order.getSelectedIndex();
			this.sortingManager.setSortOrder(SortOrder.get(index));
		});
		
		// Buttons
		this.btn_rand.addActionListener(e -> {
			String generated = SortVisualizer.randomInput(this.fld_randNumCount.getText());
			this.fld_input.setText(generated);
		});
		
		this.btn_sorted.addActionListener(e -> {
			String generated = SortVisualizer.sortedInput(this.fld_randNumCount.getText());
			this.fld_input.setText(generated);
		});
		
		this.btn_reverse.addActionListener(e -> {
			String generated = SortVisualizer.reversedInput(this.fld_randNumCount.getText());
			this.fld_input.setText(generated);
		});
		
		this.btn_sort.addActionListener(e -> {
			this.vizManager.changeToLoadingScreen();
			
			SwingWorker<SortOperationResult, Void> worker = new SwingWorker<>() {

				// Field
				private String rawNumList = fld_input.getText();
				
				@Override
				protected SortOperationResult doInBackground() throws Exception {
					return sortingManager.sort(rawNumList);
				}
				
				@Override
				protected void done() {
					try {
						SortOperationResult result = get();
						handleSortResult(result);
					} catch (OutOfMemoryError oom) {
						vizManager.setPrompt("ERROR: Ran out of memory while generating visualization.");
						vizManager.changeToPromptScreen();
					} catch (Exception e) {
						vizManager.setPrompt("ERROR: Unexpected issue: " + e.getMessage());
						vizManager.changeToPromptScreen();
						e.printStackTrace();
					}
				}
				
			}; // Worker class end
			worker.execute();
		});
	}
	
	private void handleSortResult(SortOperationResult result) {
		switch(result) {
			
			case SUCCESS:
				// Process
				vizManager.startVisualization();
				// Finish
				vizManager.setAlgName(this.sortingManager.getAlgorithm() + " SORT");
				vizManager.changeToFirstStep();
				runner.updateFrame();
				return;
				
			case FAIL_LIST_EMPTY:
				vizManager.setPrompt(
						"ERROR: The parsed list is empty.\n" +
						this.sortingManager.getFormatErrorPrompt());
				break;
				
			case FAIL_NOT_NUMERIC:
				vizManager.setPrompt(
						"ERROR: The input contains non-numeric characters.\n" +
						this.sortingManager.getFormatErrorPrompt());
				break;
				
			case FAIL_NULL_PARAM:
				vizManager.setPrompt("ERROR: Input is null.");
				break;
				
			case FAIL_NULL_LIST:
				vizManager.setPrompt("ERROR: The sorting list is null.");
				break;
				
			case FAIL_NO_ALGORITHM:
				vizManager.setPrompt("ERROR: No algorithm selected.");
				break;
				
			case FAIL_NO_SORT_ORDER:
				vizManager.setPrompt("ERROR: No sort order selected.");
				break;
				
			default:
				throw new IllegalStateException("Unexpected sort result: " + result);
		}
		vizManager.changeToPromptScreen();
	}

}
