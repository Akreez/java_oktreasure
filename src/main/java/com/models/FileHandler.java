/*
* File: FileHandler.java
* Author: Kövesdi Ákos
* Copyright: 2026, Kövesdi Ákos
* Group: Szoft II-N
* Date: 2026-02-24
* Github: https://github.com/Akreez/
* Refaktorálva: Kövesdi Ákos, 2026-02-24
* Licenc: GNU GPL
*/

package com.models;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.time.LocalDate;

public class FileHandler {

    static FileWriter fileWriter;
    String treasureName;
    static LocalDate now;

    public static void save(String treasureName){
        saveTreasureToFile(treasureName);
    }

    private static void saveTreasureToFile(String treasureName) {
        try {
            trySaveTreasureToFile(treasureName);
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
        
    }

    public static void trySaveTreasureToFile(String treasureName) throws IOException {
        fileWriter = new FileWriter("adat.txt", Charset.forName("utf-8"), true);
        fileWriter.write(treasureName + ":");

        now = LocalDate.now();

        fileWriter.write(now.toString() + "\n");
        fileWriter.close();
        
    }
}
