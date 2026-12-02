package se.iths.dario.employeeregister.model;

public class Avdelning {
    private int avdelningId;
    private String namn;

    public Avdelning(int avdelningId, String namn) {
        this.avdelningId = avdelningId;
        this.namn = namn;
    }

    public int getAvdelningId() {
        return avdelningId;
    }

    public String getNamn() {
        return namn;
    }

}

