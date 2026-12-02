package se.iths.dario.employeeregister.model;

import se.iths.dario.employeeregister.model.Anstalld;
import se.iths.dario.employeeregister.model.Avdelning;
import se.iths.dario.employeeregister.model.Passerkort;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Avdelning it = new Avdelning(1, "IT-utveckling");
        Avdelning hr = new Avdelning(2, "HR");
        Avdelning ekonomi = new Avdelning(3, "Ekonomi");
        Avdelning marknad = new Avdelning(4, "Marknad");

        Anstalld anna = new Anstalld(1, "Anna", "Andersson", it);
        Anstalld erik = new Anstalld(2, "Erik", "Ekström", it);
        Anstalld sara = new Anstalld(3, "Sara", "Svensson", hr);
        Anstalld johan = new Anstalld(4, "Johan", "Johansson", ekonomi);

        anna.setPasserkort(new Passerkort(1, "PK-1001", LocalDate.of(2025, 1, 15)));
        erik.setPasserkort(new Passerkort(2, "PK-1002", LocalDate.of(2025, 2, 1)));
        sara.setPasserkort(new Passerkort(3, "PK-1003", LocalDate.of(2025, 3, 10)));

        List<Anstalld> allaAnstallda = List.of(anna, erik, sara, johan);

        for (Anstalld a : allaAnstallda) {
            String kortInfo = (a.getPasserkort() != null)
                    ? a.getPasserkort().toString()
                    : "Inget passerkort";

            System.out.println(a.getFullstandigtNamn()
                    + " | Avdelning: " + a.getAvdelning().getNamn()
                    + " | Passerkort: " + kortInfo);
        }
    }
}

