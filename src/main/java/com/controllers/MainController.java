/*
* File: MainController.java
* Author: Kövesdi Ákos
* Copyright: 2026, Kövesdi Ákos
* Group: Szoft II-N
* Date: 2026-02-24
* Github: https://github.com/Akreez/
* Refaktorálva: Kövesdi Ákos, 2026-02-24
* Licenc: GNU GPL
*/
package com.controllers;

import com.models.FileHandler;
import com.views.MainView;

public class MainController {
    public static void start() {
        MainView view = new MainView();
        view.printHeader();
        
        String name = view.askForTreasureName();
        
        if (!name.isEmpty()) {
            FileHandler.save(name);
            view.showMessage("Sikeres mentés.");
        }
    }
}