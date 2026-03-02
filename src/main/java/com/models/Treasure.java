/*
* File: Treasure.java
* Author: Kövesdi Ákos
* Copyright: 2026, Kövesdi Ákos
* Group: Szoft II-N
* Date: 2026-02-24
* Github: https://github.com/Akreez/
* Refaktorálva: Kövesdi Ákos, 2026-02-24
* Licenc: GNU GPL
*/

package com.models;

import java.time.LocalDate;

public class Treasure {

    private String name;
    private LocalDate date;
    
    public Treasure(String name, LocalDate date) {
        this.name = name;
        this.date = date;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }

    
}