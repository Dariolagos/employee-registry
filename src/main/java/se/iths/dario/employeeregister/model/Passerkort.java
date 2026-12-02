package se.iths.dario.employeeregister.model;

import java.time.LocalDate;

public class Passerkort {
    private int passerkortId;
    private String kortnummer;
    private LocalDate utfordatDatum;

    public Passerkort(int passerkortId, String kortnummer, LocalDate utfordatDatum) {
        this.passerkortId = passerkortId;
        this.kortnummer = kortnummer;
        this.utfordatDatum = utfordatDatum;
    }

    public int getPasserkortId() {
        return passerkortId;
    }

    public String getKortnummer() {
        return kortnummer;
    }

    public LocalDate getUtfordatDatum() {
        return utfordatDatum;
    }

    @Override
    public String toString() {
        return kortnummer + " (utfärdat " + utfordatDatum + ")";
    }

}
