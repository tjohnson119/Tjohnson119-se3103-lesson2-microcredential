package test;

import model.Coin;
import model.Dime;
import model.Nickel;
import model.Quarter;

public class AssignmentException {
	public static void main(String[] args){
		// n1 = n2
		int n1 = 10;
		int n2 = 20;
		n1 = n2; // valid assignment
		double d1 = 5.5;
		// n1 = d1; // invalid assignment
		n1 = (int) d1; // valid with casting
		d1 = n1; // valid assignment

		Coin c;
		// c = new Coin(20, 20); // error ,abstract class
		Dime d2 = new Dime();
		Quarter q = new Quarter();
		Nickel n = new Nickel();

		c = d2; // valid assignment
		// d2 = c; //invalid assignment
		c = q; // valid assignment
		c = n;

		// create an array of Coins with mixed coin types
		Coin[] coins = new Coin[3];
		coins[0] = d2;
		coins[1] = q;
		coins[2] = n;

		for (Coin coin : coins) {
			System.out.println("Coin value: " + coin.getValue() + ", size: " + coin.getSize());
		}

	}

}
