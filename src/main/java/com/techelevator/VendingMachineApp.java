package com.techelevator;

import java.io.FileNotFoundException;
import java.util.Scanner;

public class VendingMachineApp {

	protected static Scanner userInput = new Scanner(System.in);

	public static void main(String[] args) throws FileNotFoundException {

		// create a vending machine object
		VendingMachine astroMatic8000 = new VendingMachine();
		astroMatic8000.startup();

		// begin main menu loop
		while (true) {
			astroMatic8000.mainMenu();
			int menuSelection = astroMatic8000.promptMenuSelection();

			// (1) view supply manifest
			if (menuSelection == 1) {
				astroMatic8000.viewSupplyManifest();
				astroMatic8000.anythingElse();

			// (2) initiate purchase
			} else if (menuSelection == 2) {

				// begin purchase menu loop
				boolean purchasing = true;
				while (purchasing) {
					astroMatic8000.purchaseMenu();
					int purchaseMenuSelection = astroMatic8000.promptMenuSelection();

					// (1) upload credits
					if (purchaseMenuSelection == 1) {
						astroMatic8000.uploadCredits();

					// (2) select provision
					} else if (purchaseMenuSelection == 2) {
						astroMatic8000.provisionsMenu();
						String provisionSelection = astroMatic8000.promptSlotCode();
						boolean selectingProvision = provisionSelection != null;
						while (selectingProvision) {
							astroMatic8000.purchaseProvision(provisionSelection);
							selectingProvision = false;
						}

					// (3) complete transaction
					} else if (purchaseMenuSelection == 3) {
						astroMatic8000.dispenseChange();
						purchasing = false;
					} else {
						astroMatic8000.invalidPurchaseSelection();
					}
				}
			// (3) exit
			} else if (menuSelection == 3) {
				astroMatic8000.goodbyeMessage();
				break;

			// (4 - hidden) generate starmap report
			} else if (menuSelection == 4) {
				astroMatic8000.generateStarMapReport();
				astroMatic8000.starMapReportMessage();
				astroMatic8000.goodbyeMessage();
				break;
			} else {
				astroMatic8000.invalidMainMenuSelection();
			}
		}
	}
}
