package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;

import javax.swing.JPanel;

import controller.App;

public class AppCanvas extends JPanel {

	public static final int CANVAS_WIDTH = 700;
	public static final int CANVAS_HEIGHT = 300;

	public static final int X_POS = 90;
	public static final int Y_TITLE = 50;
	public static final int Y_NICKEL = 150;
	public static final int Y_DIME = 200;
	public static final int Y_QUARTER = 250;
	public static final int Y_PENNY = 100;

	final Font titleFont = new Font("Courier New", Font.BOLD, 30);
	final Font coinFont = new Font("Courier New", Font.ITALIC, 14);

	final Color nickColor = Color.RED;
	final Color dimeColor = Color.BLUE;
	final Color quarterColor = Color.MAGENTA;
	final Color pennyColor = Color.ORANGE;
	

	

	public AppCanvas() {
		setPreferredSize(new Dimension(CANVAS_WIDTH, CANVAS_HEIGHT));
	}

	private void drawTextStrings(Graphics2D g2) {
		var cd = App.coinDispenser;
		g2.setFont(titleFont);
		var title = String.format("Coin Dispenser (balance = %d\u00A2)", cd.getBalance());
		g2.drawString(title, X_POS, Y_TITLE);

		g2.setFont(coinFont);
		var pennyText = String.format("Pennies (%d of %d)", cd.getSlotPennies().size(), cd.maxPennies);
		g2.drawString(pennyText, X_POS, Y_PENNY);
		var nickelText = String.format("Nickels (%d of %d)", cd.getSlotNickels().size(), cd.maxNickels);
		g2.drawString(nickelText, X_POS, Y_NICKEL);
		var dimeText = String.format("Dimes (%d of %d)", cd.getSlotDimes().size(), cd.maxDimes);
		g2.drawString(dimeText, X_POS, Y_DIME);
		var quarterText = String.format("Quarters (%d of %d)", cd.getSlotQuarters().size(), cd.maxQuarters);
		g2.drawString(quarterText, X_POS, Y_QUARTER);
	
	}

	private void drawCoin(Graphics2D g2, model.Coin c) {
		var e = new Ellipse2D.Float(c.getX(), c.getY(), c.getSize(), c.getSize());
		g2.fill(e); // g2.draw(e);

	}

	private void drawCoinSlots(Graphics2D g2) {
		g2.setColor(pennyColor);
		for (var c : App.coinDispenser.getSlotPennies()) {
			drawCoin(g2, c);
		}
		g2.setColor(nickColor);
		for (var c : App.coinDispenser.getSlotNickels()) {
			drawCoin(g2, c);
		}
		g2.setColor(dimeColor);
		for (var c : App.coinDispenser.getSlotDimes()) {
			drawCoin(g2, c);
		}
		g2.setColor(quarterColor);
		for (var c : App.coinDispenser.getSlotQuarters()) {
			drawCoin(g2, c);
		}
	
	}

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D) g;

		drawTextStrings(g2);
		drawCoinSlots(g2);
	}
	
}
