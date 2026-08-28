package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import model.Coin;
import model.CoinDispenser;
import model.Dime;
import model.Nickel;
import model.Quarter;
import view.AppCanvas;

public class InsertButtonListener implements ActionListener{

	@Override
	public void actionPerformed(ActionEvent e) {
		System.out.println("Insert button clicked");
		Coin newCoin = null;
		CoinDispenser cd = App.coinDispenser;
		int x = 0;
		int y = 0;
		if (cd.selectedCoin instanceof Nickel) {
			if (cd.getSlotNickels().size() >= cd.maxNickels) {
				throw new IllegalStateException("Nickel slot is full");
			}
			newCoin = new Nickel();
			x = AppCanvas.X_POS + cd.getSlotNickels().size() * (Nickel.SIZE + 10);
			y = AppCanvas.Y_NICKEL;
		} else if (cd.selectedCoin instanceof Dime) {
			if (cd.getSlotDimes().size() >= cd.maxDimes) {
				throw new IllegalStateException("Dime slot is full");
			}
			newCoin = new model.Dime();
			x = AppCanvas.X_POS + cd.getSlotDimes().size() * (Dime.SIZE + 10);
			y = AppCanvas.Y_DIME;
		} else if (cd.selectedCoin instanceof Quarter) {
			if (cd.getSlotQuarters().size() >= cd.maxQuarters) {
				throw new IllegalStateException("Quarter slot is full");
			}
			newCoin = new model.Quarter();
			x = AppCanvas.X_POS + cd.getSlotQuarters().size() * (Quarter.SIZE + 10);
			y = AppCanvas.Y_QUARTER;
		} 
		if (newCoin == null) {
			// should not happen 
			throw new IllegalStateException("No coin selected");
		}
		newCoin.setLocation(x, y);
		cd.selectedCoin = newCoin;
		cd.insertSelectedCoin();
		App.win.updateWindow();

		var info = String.format ("nickels: %d, dimes: %d, quarters: %d",
		 		cd.getSlotNickels().size(), 
				cd.getSlotDimes().size(), 
				cd.getSlotQuarters().size());
		System.out.println("After insertion: " + info);
	}
	
}
