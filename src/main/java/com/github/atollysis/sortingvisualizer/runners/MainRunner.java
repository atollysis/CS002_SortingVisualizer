package com.github.atollysis.sortingvisualizer.runners;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.github.atollysis.sortingvisualizer.gui.panels.ControlsPanel;
import com.github.atollysis.sortingvisualizer.gui.panels.InputPanel;
import com.github.atollysis.sortingvisualizer.gui.panels.VizPanel;
import com.github.atollysis.sortingvisualizer.sorting.SortVisualizer;
import com.github.atollysis.sortingvisualizer.sorting.SortingManager;
import com.github.atollysis.sortingvisualizer.visualizer.VizManager;

public class MainRunner extends JFrame {
	
	/*
	 * FIELDS
	 */

	private static final long serialVersionUID = 1L;
	
	private SortVisualizer sortVisualizer;
	
	private SortingManager sortingManager;
	private VizManager vizManager;
	
	private JPanel contentPane = new JPanel();
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MainRunner frame = new MainRunner();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MainRunner() {
		this.setupLayout();
		this.updateFrame();
	}
	
	private void setupLayout() {
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(100, 100, 450, 300);
		this.contentPane.setBorder(new EmptyBorder(0, 0, 0, 0));
		this.setContentPane(contentPane);
		// Back
		sortVisualizer = new SortVisualizer();
		sortingManager = new SortingManager(sortVisualizer);
		vizManager = new VizManager(sortVisualizer);
		// Front
		InputPanel inputPanel = new InputPanel(this);
		VizPanel vizPanel = new VizPanel(this);
		ControlsPanel controlsPanel = new ControlsPanel(this);
		
		vizManager.setVizPanel(vizPanel);
		vizManager.setControlsPanel(controlsPanel);
		
		contentPane.setLayout(new BorderLayout());
		contentPane.add(inputPanel,		BorderLayout.NORTH);
		contentPane.add(vizPanel,		BorderLayout.CENTER);
		contentPane.add(controlsPanel,	BorderLayout.SOUTH);
	}
	
	/*
	 * SERVICE
	 */
	
	public void updateFrame() {
		this.pack();
		Dimension minDims = new Dimension(
				this.getSize().width,
				this.getSize().height);
		this.setMinimumSize(minDims);
	}
	
	/*
	 * GETTERS
	 */
	
	public SortingManager getSortingManager() {
		return this.sortingManager;
	}
	
	public VizManager getVizManager() {
		return this.vizManager;
	}

}
