package test;

import model.CoinDispenser;
import model.Dime;
import model.Nickel;
import model.Penny;
import model.Quarter;

public class CoinDispenserTester {
	public static void main(String[] args) {
		testNewDispenserIsEmpty();
		testCoinValuesAndSizes();
		testInsertPenny();
		testInsertNickel();
		testInsertDime();
		testInsertQuarter();
		testInsertDifferentCoinsAndCalculateBalance();
		testCannotExceedPennyCapacity();
		testCannotExceedNickelCapacity();
		testCannotExceedDimeCapacity();
		testCannotExceedQuarterCapacity();
		testRemovePenny();
		testRemoveNickel();
		testRemoveDime();
		testRemoveQuarter();
		testRemoveDifferentCoinsKeepsOtherSlots();
		testCannotRemoveFromEmptySlots();
		testCannotInsertNullCoin();

		System.out.println("All CoinDispenser tests passed.");
	}

	public static void testNewDispenserIsEmpty() {
		CoinDispenser dispenser = new CoinDispenser(2, 3, 4, 5);

		check(dispenser.getSlotNickels().isEmpty(), "Nickel slot should start empty");
		check(dispenser.getSlotDimes().isEmpty(), "Dime slot should start empty");
		check(dispenser.getSlotQuarters().isEmpty(), "Quarter slot should start empty");
		check(dispenser.getSlotPennies().isEmpty(), "Penny slot should start empty");
		check(dispenser.getBalance() == 0, "New dispenser should have zero balance");
	}

	public static void testCoinValuesAndSizes() {
		Penny penny = new Penny();
		Nickel nickel = new Nickel();
		Dime dime = new Dime();
		Quarter quarter = new Quarter();

		check(penny.getValue() == 1, "Penny should be worth 1");
		check(penny.getSize() == 10, "Penny should have size 10");
		check(nickel.getValue() == 5, "Nickel should be worth 5");
		check(nickel.getSize() == 24, "Nickel should have size 24");
		check(dime.getValue() == 10, "Dime should be worth 10");
		check(dime.getSize() == 20, "Dime should have size 20");
		check(quarter.getValue() == 25, "Quarter should be worth 25");
		check(quarter.getSize() == 28, "Quarter should have size 28");
	}

	public static void testInsertPenny() {
		CoinDispenser dispenser = new CoinDispenser(2, 2, 2, 2);
		Penny penny = new Penny();

		dispenser.selectedCoin = penny;
		dispenser.insertSelectedCoin();

		check(dispenser.getSlotPennies().size() == 1, "One penny should be inserted");
		check(dispenser.getSlotPennies().get(0) == penny, "Inserted penny should be stored");
		check(dispenser.getBalance() == 1, "Balance should include the penny");
	}

	public static void testInsertNickel() {
		CoinDispenser dispenser = new CoinDispenser(2, 2, 2, 2);
		Nickel nickel = new Nickel();

		dispenser.selectedCoin = nickel;
		dispenser.insertSelectedCoin();

		check(dispenser.getSlotNickels().size() == 1, "One nickel should be inserted");
		check(dispenser.getSlotNickels().get(0) == nickel, "Inserted nickel should be stored");
		check(dispenser.getBalance() == 5, "Balance should include the nickel");
	}

	public static void testInsertDime() {
		CoinDispenser dispenser = new CoinDispenser(2, 2, 2, 2);
		Dime dime = new Dime();

		dispenser.selectedCoin = dime;
		dispenser.insertSelectedCoin();

		check(dispenser.getSlotDimes().size() == 1, "One dime should be inserted");
		check(dispenser.getSlotDimes().get(0) == dime, "Inserted dime should be stored");
		check(dispenser.getBalance() == 10, "Balance should include the dime");
	}

	public static void testInsertQuarter() {
		CoinDispenser dispenser = new CoinDispenser(2, 2, 2, 2);
		Quarter quarter = new Quarter();

		dispenser.selectedCoin = quarter;
		dispenser.insertSelectedCoin();

		check(dispenser.getSlotQuarters().size() == 1, "One quarter should be inserted");
		check(dispenser.getSlotQuarters().get(0) == quarter, "Inserted quarter should be stored");
		check(dispenser.getBalance() == 25, "Balance should include the quarter");
	}

	public static void testInsertDifferentCoinsAndCalculateBalance() {
		CoinDispenser dispenser = new CoinDispenser(2, 2, 2, 2);

		dispenser.selectedCoin = new Penny();
		dispenser.insertSelectedCoin();
		dispenser.selectedCoin = new Nickel();
		dispenser.insertSelectedCoin();
		dispenser.selectedCoin = new Dime();
		dispenser.insertSelectedCoin();
		dispenser.selectedCoin = new Quarter();
		dispenser.insertSelectedCoin();

		check(dispenser.getBalance() == 41, "Balance should total all coin types including pennies");
	}

	public static void testCannotExceedPennyCapacity() {
		CoinDispenser dispenser = new CoinDispenser(1, 1, 1, 1);
		dispenser.selectedCoin = new Penny();
		dispenser.insertSelectedCoin();

		try {
			dispenser.insertSelectedCoin();
			throw new AssertionError("Full penny slot should reject another penny");
		} catch (IllegalStateException exception) {
			check(dispenser.getSlotPennies().size() == 1, "Full penny slot should not grow");
		}
	}

	public static void testCannotExceedNickelCapacity() {
		CoinDispenser dispenser = new CoinDispenser(1, 1, 1, 1);
		dispenser.selectedCoin = new Nickel();
		dispenser.insertSelectedCoin();

		try {
			dispenser.insertSelectedCoin();
			throw new AssertionError("Full nickel slot should reject another nickel");
		} catch (IllegalStateException exception) {
			check(dispenser.getSlotNickels().size() == 1, "Full nickel slot should not grow");
		}
	}

	public static void testCannotExceedDimeCapacity() {
		CoinDispenser dispenser = new CoinDispenser(1, 1, 1, 1);
		dispenser.selectedCoin = new Dime();
		dispenser.insertSelectedCoin();

		try {
			dispenser.insertSelectedCoin();
			throw new AssertionError("Full dime slot should reject another dime");
		} catch (IllegalStateException exception) {
			check(dispenser.getSlotDimes().size() == 1, "Full dime slot should not grow");
		}
	}

	public static void testCannotExceedQuarterCapacity() {
		CoinDispenser dispenser = new CoinDispenser(1, 1, 1, 1);
		dispenser.selectedCoin = new Quarter();
		dispenser.insertSelectedCoin();

		try {
			dispenser.insertSelectedCoin();
			throw new AssertionError("Full quarter slot should reject another quarter");
		} catch (IllegalStateException exception) {
			check(dispenser.getSlotQuarters().size() == 1, "Full quarter slot should not grow");
		}
	}

	public static void testRemovePenny() {
		CoinDispenser dispenser = new CoinDispenser(2, 2, 2, 2);
		dispenser.selectedCoin = new Penny();
		dispenser.insertSelectedCoin();
		dispenser.removeSelectedCoin();

		check(dispenser.getSlotPennies().isEmpty(), "Penny should be removed");
		check(dispenser.getBalance() == 0, "Balance should decrease after removing penny");
	}

	public static void testRemoveNickel() {
		CoinDispenser dispenser = new CoinDispenser(2, 2, 2, 2);
		dispenser.selectedCoin = new Nickel();
		dispenser.insertSelectedCoin();
		dispenser.removeSelectedCoin();

		check(dispenser.getSlotNickels().isEmpty(), "Nickel should be removed");
		check(dispenser.getBalance() == 0, "Balance should decrease after removing nickel");
	}

	public static void testRemoveDime() {
		CoinDispenser dispenser = new CoinDispenser(2, 2, 2, 2);
		dispenser.selectedCoin = new Dime();
		dispenser.insertSelectedCoin();
		dispenser.removeSelectedCoin();

		check(dispenser.getSlotDimes().isEmpty(), "Dime should be removed");
		check(dispenser.getBalance() == 0, "Balance should decrease after removing dime");
	}

	public static void testRemoveQuarter() {
		CoinDispenser dispenser = new CoinDispenser(2, 2, 2, 2);
		dispenser.selectedCoin = new Quarter();
		dispenser.insertSelectedCoin();
		dispenser.removeSelectedCoin();

		check(dispenser.getSlotQuarters().isEmpty(), "Quarter should be removed");
		check(dispenser.getBalance() == 0, "Balance should decrease after removing quarter");
	}

	public static void testRemoveDifferentCoinsKeepsOtherSlots() {
		CoinDispenser dispenser = new CoinDispenser(2, 2, 2, 2);
		dispenser.selectedCoin = new Penny();
		dispenser.insertSelectedCoin();
		dispenser.selectedCoin = new Nickel();
		dispenser.insertSelectedCoin();
		dispenser.selectedCoin = new Dime();
		dispenser.insertSelectedCoin();
		dispenser.selectedCoin = new Quarter();
		dispenser.insertSelectedCoin();

		dispenser.selectedCoin = new Dime();
		dispenser.removeSelectedCoin();

		check(dispenser.getSlotPennies().size() == 1, "Removing a dime should keep the penny");
		check(dispenser.getSlotNickels().size() == 1, "Removing a dime should keep the nickel");
		check(dispenser.getSlotDimes().isEmpty(), "Dime should be removed from its slot");
		check(dispenser.getSlotQuarters().size() == 1, "Removing a dime should keep the quarter");
		check(dispenser.getBalance() == 31, "Balance should update after removing a dime");
	}

	public static void testCannotRemoveFromEmptySlots() {
		CoinDispenser dispenser = new CoinDispenser(1, 1, 1, 1);
		dispenser.selectedCoin = new Nickel();

		try {
			dispenser.removeSelectedCoin();
			throw new AssertionError("Empty nickel slot should reject removal");
		} catch (IllegalStateException exception) {
			check(dispenser.getBalance() == 0, "Failed removal should not change balance");
		}
	}

	public static void testCannotInsertNullCoin() {
		CoinDispenser dispenser = new CoinDispenser(1, 1, 1, 1);
		dispenser.selectedCoin = null;

		try {
			dispenser.insertSelectedCoin();
			throw new AssertionError("Null coin should be rejected");
		} catch (IllegalArgumentException exception) {
			check(dispenser.getBalance() == 0, "Invalid insertion should not change balance");
		}
	}

	private static void check(boolean condition, String message) {
		if (!condition) {
			throw new AssertionError(message);
		}
	}
}
