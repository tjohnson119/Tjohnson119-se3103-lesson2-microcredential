package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import model.Coin;
import model.Dime;
import model.Nickel;
import model.Penny;
import model.Quarter;

public class CoinTypeButtonListener implements ActionListener {

	@Override
	public void actionPerformed(ActionEvent e) {
		Coin coin = null;
		var buttonCommand = e.getActionCommand();
		switch (buttonCommand) {
			case "nickel":
				coin = new Nickel();
				break;
			case "dime":
				coin = new Dime();
				break;
			case "quarter":
				coin = new Quarter();
				break;
			case "penny":
				coin = new Penny();
				break;
			default:
				throw new IllegalArgumentException("Unknown coin type: " + buttonCommand);
		}

		App.coinDispenser.selectedCoin = coin;
		App.win.updateWindow();
		System.out.println("Coin type button clicked: " + coin);

	}
	
}
