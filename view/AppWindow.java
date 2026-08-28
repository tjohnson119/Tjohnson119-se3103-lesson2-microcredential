package view;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.border.TitledBorder;

import controller.App;
import controller.CoinTypeButtonListener;
import controller.InsertButtonListener;
import controller.RemoveButtonListener;
import model.Coin;
import model.Dime;
import model.Nickel;
import model.Penny;
import model.Quarter;

public class AppWindow extends JFrame {

	private final AppCanvas canvas = new AppCanvas();
	private JButton insertButton;
	private JButton removeButton;

	public static final String NICKEL_BUTTON_ACTION = "nickel";
	public static final String DIME_BUTTON_ACTION = "dime";
	public static final String QUARTER_BUTTON_ACTION = "quarter";
	public static final String PENNY_BUTTON_ACTION = "penny";
	public static final String INSERT_BUTTON_ACTION = "Insert";
	public static final String REMOVE_BUTTON_ACTION = "Remove";

	public void init() {
		setTitle("Coin Dispenser");
		setLocation(300, 200);

		var cp = getContentPane();
		cp.add(canvas, BorderLayout.CENTER);

		JPanel southPanel = new JPanel();
		cp.add(southPanel, BorderLayout.SOUTH);

		southPanel.setLayout(new GridLayout(2, 1));

		JPanel coinTypePanel = new JPanel();
		coinTypePanel.setBorder(new TitledBorder("Coin Type"));

		// 4 radio button
		Coin selectedCoin = App.coinDispenser.selectedCoin;
		JRadioButton pennyButton = new JRadioButton(PENNY_BUTTON_ACTION, selectedCoin instanceof Penny);
		JRadioButton nickelButton = new JRadioButton(NICKEL_BUTTON_ACTION, selectedCoin instanceof Nickel);
		JRadioButton dimeButton = new JRadioButton(DIME_BUTTON_ACTION, selectedCoin instanceof Dime);
		JRadioButton quarterButton = new JRadioButton(QUARTER_BUTTON_ACTION, selectedCoin instanceof Quarter);
	
		coinTypePanel.add(pennyButton);
		coinTypePanel.add(nickelButton);
		coinTypePanel.add(dimeButton);	
		coinTypePanel.add(quarterButton);
		southPanel.add(coinTypePanel);


		// add button listeners
		CoinTypeButtonListener coinTypeButtonListener = new CoinTypeButtonListener();
		pennyButton.addActionListener(coinTypeButtonListener);
		nickelButton.addActionListener(coinTypeButtonListener);
		dimeButton.addActionListener(coinTypeButtonListener);
		quarterButton.addActionListener(coinTypeButtonListener);
		

		// group the radio buttons
		ButtonGroup coinTypeGroup = new ButtonGroup();
		coinTypeGroup.add(pennyButton);
		coinTypeGroup.add(nickelButton);
		coinTypeGroup.add(dimeButton);
		coinTypeGroup.add(quarterButton);


		JPanel actionPanel = new JPanel();
		actionPanel.setBorder(new TitledBorder("Action"));
		insertButton = new JButton(INSERT_BUTTON_ACTION);
		removeButton = new JButton(REMOVE_BUTTON_ACTION);
		var exitButton = new JButton("Exit");
		actionPanel.add(insertButton);
		actionPanel.add(removeButton);
		actionPanel.add(exitButton);
		southPanel.add(actionPanel);

		//listeners for insert, remove, exit
		InsertButtonListener insertButtonListener = new InsertButtonListener();
		insertButton.addActionListener(insertButtonListener);
		RemoveButtonListener removeButtonListener = new RemoveButtonListener();
		removeButton.addActionListener(removeButtonListener);
		exitButton.addActionListener(e -> System.exit(0));
		// exit listener; in strict MVC this would be in a controller
		updateWindow();

	}

	public void updateWindow() {
		// updated components on the window
		Coin selectedCoin = App.coinDispenser.selectedCoin;
		int coinCount = 0;
		int maxAllowed = 0;
		if (selectedCoin instanceof Nickel) {
			coinCount = App.coinDispenser.getSlotNickels().size();
			maxAllowed = App.coinDispenser.maxNickels;
		} else if (selectedCoin instanceof Dime) {
			coinCount = App.coinDispenser.getSlotDimes().size();
			maxAllowed = App.coinDispenser.maxDimes;
		} else if (selectedCoin instanceof Quarter) {
			coinCount = App.coinDispenser.getSlotQuarters().size();
			maxAllowed = App.coinDispenser.maxQuarters;
		} else if (selectedCoin instanceof Penny) {
			coinCount = App.coinDispenser.getSlotPennies().size();
			maxAllowed = App.coinDispenser.maxPennies;
		}
		insertButton.setEnabled(coinCount < maxAllowed);
		removeButton.setEnabled(coinCount > 0);

		canvas.repaint();
	}
	
}
