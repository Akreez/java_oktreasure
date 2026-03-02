/*
* File: MainView.java
* Author: Kövesdi Ákos
* Copyright: 2026, Kövesdi Ákos
* Group: Szoft II-N
* Date: 2026-02-24
* Github: https://github.com/Akreez/
* Refaktorálva: Kövesdi Ákos, 2026-02-24
* Licenc: GNU GPL
*/
package com.views;

import java.util.Scanner;

public class MainView {
    public void printHeader() {
        System.out.println("Műkincs tároló");
    }

    public String askForTreasureName() {
        System.out.print("Műkincs: ");
        Scanner scanner = new Scanner(System.in);
        return scanner.nextLine();
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
}