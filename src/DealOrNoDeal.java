import javax.swing.*;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.Scanner;

public class DealOrNoDeal extends JPanel {

	String name;
	ImageIcon img;

	// All 23 briefcase images, stored in an array so we can pick one by index
	// (this is the answer to the old "must I use loops and random numbers?" note:
	//  put the icons in an array and index into it instead of 23 if/else branches).
	private ImageIcon[] caseImages;

	public JFrame frame;
	private String[] cases;

	// Which briefcase the player chose (-1 means "not chosen yet")
	private int choice = -1;

	public DealOrNoDeal() {
		// Load the 23 briefcase images into the array
		caseImages = new ImageIcon[23];
		for (int i = 0; i < caseImages.length; i++) {
			// images are named "briefcases (1).jpg" ... "briefcases (23).jpg"
			caseImages[i] = new ImageIcon("briefcases (" + (i + 1) + ").jpg");
		}

		// Labels shown to the player in the chooser (1..23)
		cases = new String[23];
		for (int i = 0; i < cases.length; i++) {
			cases[i] = String.valueOf(i + 1);
		}

		// JPanel set up.
		setLayout(null);
		setBackground(Color.WHITE);
		setFocusable(true);
		requestFocus();

		// JFrame setup.
		frame = new JFrame();
		frame.setContentPane(this);
		frame.setSize(500, 500);
		frame.setLocationRelativeTo(null);
		frame.setResizable(false);
		frame.setTitle("Deal Or No Deal");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);

		// Ask the player to choose a briefcase. showOptionDialog returns the
		// index of the chosen option (0-based), or -1 if the dialog is closed.
		choice = JOptionPane.showOptionDialog(
				frame,
				"Choose your briefcase",
				"DEAL OR NO DEAL",
				JOptionPane.DEFAULT_OPTION,
				JOptionPane.QUESTION_MESSAGE,
				null,
				cases,
				cases[0]);

		// Redraw now that a choice has been made
		repaint();
	}

	public static String Introduction() {
		System.out.println("Welcome to Deal or No Deal");

		Scanner scan = new Scanner(System.in);

		System.out.println("Enter your name:");
		String name = scan.nextLine();

		System.out.println("\nHere are the instructions to this game.\nThis is a one player game."
				+ "\nThere are 23 sealed and identical briefcases."
				+ "\nYou must choose your briefcase, this will be yours for the round."
				+ "\nThe goal is to get the briefcase with the largest amount of money, as you try to sell it to the banker for the largest amount of money possible"
				+ "\nIn the first round you will choose 5 briefcases, and you will then receive an offer from the banker."
				+ "\nYou must then choose: Deal or No Deal."
				+ "\nIf you accept deal, the game will end."
				+ "\nIf you accept no deal, this will continue till you accept a deal, or there is one briefcase left."
				+ "\nWhen the last two briefcases are left, the banker will give you their final offer."
				+ "\nIf you do not accept the banker's offer, you win the amount that is in your briefcase."
				+ "\nThis is the end of the game."
				+ "\nYou may now choose to play a mini-game.");

		return name;
	}

	public static double[] Briefcases() {
		double[] money = {0.1, 1.0, 5.0, 10.0, 25.0, 50.0, 75.0, 100.0, 200.0, 300.0, 400.0, 500.0,
				750.0, 1000.0, 5000.0, 10000.0, 25000.0, 50000.0, 75000.0, 100000.0, 200000.0,
				300000.0, 400000.0, 500000.0, 750000.0, 1000000.0};
		return money;
	}

	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D) g;

		// Draw the chosen briefcase (if one has been picked)
		if (choice >= 0 && choice < caseImages.length) {
			g2.drawImage(caseImages[choice].getImage(), 100, 50, this);
		}
	}

	public static int BriefcaseChoice() {
		return 0;
	}

	public static void main(String[] args) {
		String name = Introduction();
		System.out.println(name);

		double[] money = Briefcases();

		new DealOrNoDeal();
	}
}
