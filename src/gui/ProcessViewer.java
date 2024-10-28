package gui;

import javax.swing.*;
import javax.swing.border.TitledBorder;

import utilities.Ingredient;
import utilities.Recipe;
import utilities.Step;
import utilities.Unit;
import utilities.Utensil;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Class for handling a Process Viewer, it will present the utensils needed and
 * steps to use in order to prepare the meal or recipe provided.
 * 
 * @author Alston Knight
 * @version Sprint 1
 */
public class ProcessViewer extends JFrame implements Viewer {

	private static final long serialVersionUID = 1L;
	
	private Recipe recipe;
	
	private JPanel topPanel;
	// private JPanel iconPanel;
	private JTextArea utensilsTextArea;
	private JScrollPane utensilsScrollPane;
	private JTextArea stepsTextArea;
	private JScrollPane stepsScrollPane;
	
	private String utensilText;
	private String stepsText;

	/**
	 * Default Constructor - For now just creates and empty window.
	 */
	public ProcessViewer(Recipe recipe) {
		this.recipe = recipe;
		initializeFrame(recipe.getName());
		initializeComponents();
		layoutComponents();
		setVisible(true);
	}

	/**
	 * Method for initializing the JFrame with the relevant information.
	 */
	private void initializeFrame(String title) {
		setTitle("KiLowBites Process Viewer   " + title);
		setSize(500, 400);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());
	}

	/**
	 * Method for initializing components such as the Panel, Scroll area etc.
	 */
	private void initializeComponents() {
		topPanel = new JPanel(new BorderLayout());

		// iconPanel = createIconPanel();

		utensilsTextArea = new JTextArea(3, 30);
		utensilsTextArea.setEditable(false);
		utensilsScrollPane = createScrollPane(utensilsTextArea, "Utensils");
		utensilText = "";
		stepsScrollPane = createScrollPane(stepsTextArea, "Steps");
		for (Utensil ut : recipe.getUtensils()) {
			utensilText = utensilText + ut.toString() + "\n";
		}
		utensilsTextArea.setText(utensilText);

		stepsTextArea = new JTextArea(6, 30);
		stepsTextArea.setEditable(false);
		stepsText = "";
		stepsScrollPane = createScrollPane(stepsTextArea, "Steps");
		for (Step step : recipe.getSteps()) {
			stepsText = stepsText + step.toString() + "\n";
		}
		stepsTextArea.setText(stepsText);
	}

	/**
	 * Method for setting up the layout of the panels.
	 */
	private void layoutComponents() {
		// topPanel.add(iconPanel, BorderLayout.WEST);
		topPanel.add(utensilsScrollPane, BorderLayout.SOUTH);

		add(topPanel, BorderLayout.NORTH);
		add(stepsScrollPane, BorderLayout.CENTER);
	}

	/**
	 * Method for creating and returning an Icon panel that handles the importing of
	 * the PNG icon to use with the JButton.
	 * 
	 * @return JPanel - A JPanel that has the icon.
	 */
//	private JPanel createIconPanel() {
//		JPanel iconPanel = new JPanel();
//		iconPanel.setLayout(new BoxLayout(iconPanel, BoxLayout.Y_AXIS));
//
//		try {
//			ImageIcon printIconImage = new ImageIcon(this.getClass().getResource("../icons/print_24dp_434343.png"));
//			Image orgImg = printIconImage.getImage();
//			Image newImg = orgImg.getScaledInstance(orgImg.getWidth(iconPanel) / 3, orgImg.getHeight(iconPanel) / 3, java.awt.Image.SCALE_SMOOTH);
//			
//			// WILL NEED LATER
//			//JButton printButton = GUIUtils.createIconButton(new ImageIcon(newImg));
//			//iconPanel.add(printButton);
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//
//		return iconPanel;
//	}

	/**
	 * Method for creating a JButton with a desired Icon.
	 * 
	 * @param icon The icon to use on the JButton
	 * @return a JButton that uses the provided Icon.
	 */
//	private JButton createIconButton(ImageIcon icon) {
//		JButton button = new JButton(icon);
//		button.setBorderPainted(false);
//		button.setFocusPainted(false);
//		button.setContentAreaFilled(false);
//		button.setPreferredSize(new Dimension(icon.getIconWidth(), icon.getIconHeight()));
//
//		button.addActionListener(new ActionListener() {
//			@Override
//			public void actionPerformed(ActionEvent e) {
//				onPrintButtonClick();
//			}
//		});
//
//		return button;
//	}

	private JScrollPane createScrollPane(JTextArea textArea, String title) {
		JScrollPane scrollPane = new JScrollPane(textArea);
		scrollPane.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK), title,
				TitledBorder.LEFT, TitledBorder.TOP));

		return scrollPane;
	}

	/**
	 * Method for handling when the print button is clicked. TODO: Handle formatting
	 * of the g2d when printing
	 */
//	private void onPrintButtonClick() {
//		System.out.println("Print button clicked");
//		JFrame frame = this;
//		
//		PrinterJob printerJob = PrinterJob.getPrinterJob();
//		printerJob.setPrintable(new Printable() {
//
//			@Override
//			public int print(Graphics graphics, PageFormat pageFormat, int pageIndex) throws PrinterException {
//				if (pageIndex > 0) {
//					return NO_SUCH_PAGE;
//				}
//				
//				Graphics2D g2d = (Graphics2D) graphics;
//				g2d.translate(pageFormat.getImageableX(), pageFormat.getImageableY());
//				frame.print(g2d);
//				return PAGE_EXISTS;
//			}
//			
//		});
//		
//		if (printerJob.printDialog()) {
//			try {
//				printerJob.print();
//			} catch (PrinterAbortException e) {
//				System.out.println("Unable to print...");
//			} catch (PrinterException e) {
//				System.out.println("Unable to print...");
//				e.printStackTrace();
//			}
//		}
//	}
	
	public static void main(String[] args) {
		Ingredient ing = new Ingredient("Test", "Test2", 1.0, Unit.CUP);
		Utensil ut = new Utensil("Spoon");
		Step step = new Step(ing, ut, "Something", "Some details", 2);
		Step step1 = new Step(ing, ut, "Something2", "Some details2", 1);
		
		List<Step> steps = new ArrayList<Step>();
		steps.add(step);
		steps.add(step1);
		
		List<Utensil> uts = new ArrayList<Utensil>();
		uts.add(ut);
		uts.add(ut);
		uts.add(ut);
		Recipe recipe = new Recipe("Test", 1, steps, null, uts);
		
		SwingUtilities.invokeLater((Runnable) new ProcessViewer(recipe));
	}
}
