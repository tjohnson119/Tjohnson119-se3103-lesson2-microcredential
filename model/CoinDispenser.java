package model;

import java.util.ArrayList;

public class CoinDispenser {
	public Coin selectedCoin = null;
	public final int maxPennies;
	public final int maxNickels;
	public final int maxDimes;
	public final int maxQuarters;
	private final ArrayList<Coin> slotNickels;
	private final ArrayList<Coin> slotDimes;
	private final ArrayList<Coin> slotQuarters;
	private final ArrayList<Coin> slotPennies;

	public CoinDispenser(int maxNickels, int maxDimes, int maxQuarters, int maxPennies) {
		if (maxNickels < 0 || maxDimes < 0 || maxQuarters < 0 || maxPennies < 0) {
			throw new IllegalArgumentException("Maximum capacities must be non-negative");
		}
		this.maxNickels = maxNickels;
		this.maxDimes = maxDimes;
		this.maxQuarters = maxQuarters;
		this.maxPennies = maxPennies;
		this.slotNickels = new ArrayList<>(maxNickels);
		this.slotDimes = new ArrayList<>(maxDimes);
		this.slotQuarters = new ArrayList<>(maxQuarters);
		this.slotPennies = new ArrayList<>(maxPennies);

	}

	public void insertSelectedCoin() {
		if (selectedCoin instanceof Nickel) {
			if (slotNickels.size() >= maxNickels){
				throw new IllegalStateException("Nickel slot is full");
			}
			slotNickels.add(selectedCoin);
		} else if (selectedCoin instanceof Dime) {
			if (slotDimes.size() >= maxDimes){
				throw new IllegalStateException("Dime slot is full");
			}
			slotDimes.add(selectedCoin);
		
		} else if (selectedCoin instanceof Quarter) {
			if (slotQuarters.size() >= maxQuarters){
				throw new IllegalStateException("Quarter slot is full");
			}
			slotQuarters.add(selectedCoin);
		} else if (selectedCoin instanceof Penny) {
			if (slotPennies.size() >= maxPennies){
				throw new IllegalStateException("Penny slot is full");
			}
			slotPennies.add(selectedCoin);
		} else {
			throw new IllegalArgumentException("Invalid coin type");
		}
		
	}

	public void removeSelectedCoin() {
		if (selectedCoin instanceof Nickel) {
			if(slotNickels.isEmpty()) {
				throw new IllegalStateException("No nickels to remove");
			}
			slotNickels.remove(slotNickels.size() - 1);
		} else if (selectedCoin instanceof Dime) {
			if (slotDimes.isEmpty()) {
				throw new IllegalStateException("No dimes to remove");
			}
			slotDimes.remove(slotDimes.size() - 1);
		} else if (selectedCoin instanceof Quarter) {
			if (slotQuarters.isEmpty()) {
				throw new IllegalStateException(" No quarters to remove");
			}
			slotQuarters.remove(slotQuarters.size() - 1);
		} else if (selectedCoin instanceof Penny) {
			if (slotPennies.isEmpty()) {
				throw new IllegalStateException("No pennies to remove");
			}
			slotPennies.remove(slotPennies.size() - 1);

		} else {
			throw new IllegalArgumentException("Invalid coin type");
		}
	}

	public int getBalance() {
		return slotNickels.size() * Nickel.VALUE 
		+ slotDimes.size() * Dime.VALUE + slotQuarters.size() * Quarter.VALUE + slotPennies.size() * Penny.VALUE;
	}
	
	public ArrayList<Coin> getSlotNickels() {
		return slotNickels;
	}

	public ArrayList<Coin> getSlotDimes() {
		return slotDimes;
	}

	public ArrayList<Coin> getSlotQuarters() {
		return slotQuarters;
	}

	public ArrayList<Coin> getSlotPennies() {
		return slotPennies;
	}
	
}
