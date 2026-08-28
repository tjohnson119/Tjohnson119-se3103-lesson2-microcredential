package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import model.Coin;
import model.CoinDispenser;

public class RemoveButtonListener implements ActionListener {

	@Override
	public void actionPerformed(ActionEvent e) {
		CoinDispenser cd = App.coinDispenser;
		var selectedCoin = cd.selectedCoin;
		if (selectedCoin == null) {
			// should not happen
			throw new IllegalStateException("No coin selected for removal");
		}
		if (selectedCoin instanceof Coin) {
			cd.removeSelectedCoin();
		} else {
			// should not happen
			throw new IllegalStateException("No coin selected for removal");
		}
		App.win.updateWindow();
		

	}
	
}
