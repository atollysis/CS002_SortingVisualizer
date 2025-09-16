package com.github.atollysis.sortingvisualizer.gui.panels;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.Arrays;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import com.github.atollysis.sortingvisualizer.gui.SystemPanel;
import com.github.atollysis.sortingvisualizer.runners.MainRunner;
import com.github.atollysis.sortingvisualizer.visualizer.VizManager;

public class ControlsPanel extends SystemPanel {

	/*
	 * FIELDS
	 */
	
	private static final long serialVersionUID = 1L;
	private static final int PAD_LENGTH = 3;
	
	// Buttons
	private static final Dimension BTN_DIMS = new Dimension(50, 50);
	private static final ImageIcon ICON_STEP_NEXT;
	private static final ImageIcon ICON_STEP_PREV;
	private static final ImageIcon ICON_ITER_NEXT;
	private static final ImageIcon ICON_ITER_PREV;
	private static final ImageIcon ICON_TO_END;
	private static final ImageIcon ICON_TO_START;
	private static final ImageIcon ICON_PLAY;
	private static final ImageIcon ICON_PAUSE;
	
	private JButton btn_nextStep	= new JButton(ICON_STEP_NEXT);
	private JButton btn_prevStep	= new JButton(ICON_STEP_PREV);
	private JButton btn_nextIter	= new JButton(ICON_ITER_NEXT);
	private JButton btn_prevIter	= new JButton(ICON_ITER_PREV);
	private JButton btn_toEnd		= new JButton(ICON_TO_END);
	private JButton btn_toStart		= new JButton(ICON_TO_START);
	private JButton btn_animate		= new JButton(ICON_PLAY);

	private Map<ButtonType, JButton> buttonMap = Map.ofEntries(
			Map.entry(ButtonType.TO_START,	btn_toStart),
			Map.entry(ButtonType.PREV_ITER, btn_prevIter),
			Map.entry(ButtonType.PREV_STEP, btn_prevStep),
			Map.entry(ButtonType.ANIM,		btn_animate),
			Map.entry(ButtonType.NEXT_STEP, btn_nextStep),
			Map.entry(ButtonType.NEXT_ITER, btn_nextIter),
			Map.entry(ButtonType.TO_END,	btn_toEnd)
			);
	
	// Other components
	private JLabel lbl_buttonTxt	= new JLabel(" ");
	private JTextField fld_speed = new JTextField();
	
	private JLabel lbl_algName		= newTitleLabel("NO SORT SET");
	private JLabel lbl_iterCount	= newTitleLabel("N/A");
	private JLabel lbl_stepCount	= newTitleLabel("N/A");
	
	/*
	 * STATIC BLOCK
	 */
	static {
		ICON_STEP_NEXT	= new ImageIcon(ControlsPanel.class.getResource("/icons/step-next.png"));
		ICON_STEP_PREV	= new ImageIcon(ControlsPanel.class.getResource("/icons/step-prev.png"));
		ICON_ITER_NEXT	= new ImageIcon(ControlsPanel.class.getResource("/icons/iter-next.png"));
		ICON_ITER_PREV	= new ImageIcon(ControlsPanel.class.getResource("/icons/iter-prev.png"));
		ICON_TO_END		= new ImageIcon(ControlsPanel.class.getResource("/icons/to-end.png"));
		ICON_TO_START	= new ImageIcon(ControlsPanel.class.getResource("/icons/to-start.png"));
		ICON_PLAY		= new ImageIcon(ControlsPanel.class.getResource("/icons/play.png"));
		ICON_PAUSE		= new ImageIcon(ControlsPanel.class.getResource("/icons/pause.png"));
	}
	
	/*
	 * CONSTRUCTOR
	 */
	
	public ControlsPanel(MainRunner runner) {
		super(runner);
		this.setupComponents();
		this.setupLayout();
		this.setupInteractions();
	}

	@Override
	protected void setupComponents() {
		this.lbl_buttonTxt.setFont(FONT_BODY_BOLD);
		
		this.buttonMap.values().forEach(btn -> {
			btn.setBorder(BorderFactory.createEmptyBorder());
			btn.setBackground(Color.WHITE);
			btn.setPreferredSize(BTN_DIMS);
			btn.setEnabled(false);
		});
		
		this.fld_speed.setFont(FONT_BODY);
		fld_speed.setHorizontalAlignment(JTextField.TRAILING);
		fld_speed.setText(Integer.toString(VizManager.getDefaultDelay()));
	}

	@Override
	protected void setupLayout() {
		// Controls
		JPanel rowWrapper1 = newRowGridBagWrapper();
		rowWrapper1.add(lbl_buttonTxt, newDefaultConstraints(0, 0));
		
		JPanel rowWrapper2 = newRowGridBagWrapper();
		rowWrapper2.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 0));
		Arrays.stream(ButtonType.values()).forEach(type -> {
			rowWrapper2.add(this.buttonMap.get(type));
		});
		
		JPanel rowWrapper3 = newRowGridBagWrapper();
		rowWrapper3.setPreferredSize(new Dimension(200, 60));
		rowWrapper3.setMaximumSize(new Dimension(200, 60));
		rowWrapper3.add(newLabel("Speed"), newDefaultConstraints(0, 0));
		rowWrapper3.add(this.fld_speed,    newGrowingConstraints(1, 0));
		rowWrapper3.add(newLabel("ms"),    newDefaultConstraints(2, 0));
		
		JPanel controlWrapper = newRowGridBagWrapper();
		controlWrapper.add(rowWrapper1,  newRowWrapperConstraints(0, 0));
		controlWrapper.add(rowWrapper2,  newRowWrapperConstraints(0, 1));
		GridBagConstraints c = newRowWrapperConstraints(0, 2);
		c.fill = GridBagConstraints.NONE;
		controlWrapper.add(rowWrapper3, c);
		
		// Info left
		JPanel algWrapper = newRowGridBagWrapper();
		algWrapper.add(lbl_algName, newRowWrapperConstraints(0, 0));
		
		// Info right
		JPanel countColumnWrapper = newRowGridBagWrapper();
		countColumnWrapper.add(newTitleLabel("Iteration"),	rightLabelConstraints(0, 0));
		countColumnWrapper.add(newTitleLabel("Step"),		rightLabelConstraints(0, 1));
		countColumnWrapper.add(lbl_iterCount, rightLabelConstraints(1, 0));
		countColumnWrapper.add(lbl_stepCount, rightLabelConstraints(1, 1));
		
		JPanel countWrapper = newRowGridBagWrapper();
		countWrapper.add(countColumnWrapper, newRowWrapperConstraints(0, 0));
		
		// Self
		this.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
		this.setLayout(new GridBagLayout());
		this.add(algWrapper,		newRowWrapperConstraints(0, 0));
		this.add(controlWrapper,	newRowWrapperConstraints(1, 0));
		this.add(countWrapper,		newRowWrapperConstraints(2, 0));
	}
	
	private GridBagConstraints rightLabelConstraints(int x, int y) {
		GridBagConstraints c = newDefaultConstraints(x, y);
		c.anchor = GridBagConstraints.BASELINE_TRAILING;
		c.weightx = 1;
		c.insets = new Insets(0, 0, 0, 0);
		return c;
	}

	@Override
	protected void setupInteractions() {
		// Clicking buttons
		this.btn_toStart.addActionListener(e -> {
			vizManager.toStart();
		});
		
		this.btn_prevIter.addActionListener(e -> {
			vizManager.prevIter();
		});
		
		this.btn_prevStep.addActionListener(e -> {
			vizManager.prevStep();
		});
		
		this.btn_animate.addActionListener(e -> {
			vizManager.toggleAnim();
		});
		
		this.btn_nextStep.addActionListener(e -> {
			vizManager.nextStep();
		});
		
		this.btn_nextIter.addActionListener(e -> {
			vizManager.nextIter();
		});
		
		this.btn_toEnd.addActionListener(e -> {
			vizManager.toEnd();
		});
		
		// Hovering buttons
		this.btn_toStart .addMouseListener(newHoverInteraction("Go to start"));
		this.btn_prevIter.addMouseListener(newHoverInteraction("Previous iteration"));
		this.btn_prevStep.addMouseListener(newHoverInteraction("Previous step"));
		this.btn_animate .addMouseListener(newHoverInteraction("Start/stop animation"));
		this.btn_nextStep.addMouseListener(newHoverInteraction("Next step"));
		this.btn_nextIter.addMouseListener(newHoverInteraction("Next iteration"));
		this.btn_toEnd   .addMouseListener(newHoverInteraction("Go to end"));
		
		// Speed Field
		this.fld_speed.addActionListener(e -> {
			vizManager.setDelay(fld_speed.getText());
			String spd = Integer.toString(vizManager.getDelay());
			fld_speed.setText(spd);
		});
		
		// e.g., user clicks anywhere after setting speed
		this.fld_speed.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
				vizManager.setDelay(fld_speed.getText());
				String spd = Integer.toString(vizManager.getDelay());
				fld_speed.setText(spd);
			}
		});
	}
	
	private MouseListener newHoverInteraction(String txt) {
		return new MouseListener() {

			@Override
			public void mouseEntered(MouseEvent e) {
				lbl_buttonTxt.setText(txt);
			}

			@Override
			public void mouseExited(MouseEvent e) {
				lbl_buttonTxt.setText(" ");
			}
			
			@Override
			public void mouseClicked(MouseEvent e) {}

			@Override
			public void mousePressed(MouseEvent e) {}

			@Override
			public void mouseReleased(MouseEvent e) {}
			
		};
	}
	
	/*
	 * SERVICE METHODS
	 */
	
	public void enable(ButtonType type) {
		if (type == null)
			return;
		this.buttonMap.get(type).setEnabled(true);
	}
	
	public void disable(ButtonType type) {
		if (type == null)
			return;
		this.buttonMap.get(type).setEnabled(false);
	}
	
	public void changeAnimButton(boolean isPlaying) {
		if (isPlaying) {
			this.btn_animate.setIcon(ICON_PAUSE);
		} else {
			this.btn_animate.setIcon(ICON_PLAY);
		}
	}
	
	/*
	 * SETTERS
	 */
	
	public void setAlgName(String txt) {
		this.lbl_algName.setText(txt);
	}
	
	public void setIterCount(String iterations) {
		this.lbl_iterCount.setText(padNum(iterations));
	}
	
	public void setStepCount(String steps) {
		this.lbl_stepCount.setText(padNum(steps));
	}
	
	/*
	 * HELPERS
	 */
	
	public String padNum(String num) {
		StringBuilder output = new StringBuilder(num).reverse();
		while (output.length() < PAD_LENGTH)
			output.append(' ');
		return output.reverse().toString();
	}

}
