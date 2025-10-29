package model;

public class KataModel {
    private String teks;
    private String kataCari;
    private int jumlahKata;
    private int jumlahKarakter;
    private int jumlahKalimat;
    private int jumlahParagraf;
    private int kemunculan;

    public KataModel() {
        teks = "";
        kataCari = "";
        jumlahKata = 0;
        jumlahKarakter = 0;
        jumlahKalimat = 0;
        jumlahParagraf = 0;
        kemunculan = 0;
    }

    // Getter dan Setter
    public String getTeks() {
        return teks;
    }

    public void setTeks(String teks) {
        this.teks = teks;
    }

    public String getKataCari() {
        return kataCari;
    }

    public void setKataCari(String kataCari) {
        this.kataCari = kataCari;
    }

    public int getJumlahKata() {
        return jumlahKata;
    }

    public void setJumlahKata(int jumlahKata) {
        this.jumlahKata = jumlahKata;
    }

    public int getJumlahKarakter() {
        return jumlahKarakter;
    }

    public void setJumlahKarakter(int jumlahKarakter) {
        this.jumlahKarakter = jumlahKarakter;
    }

    public int getJumlahKalimat() {
        return jumlahKalimat;
    }

    public void setJumlahKalimat(int jumlahKalimat) {
        this.jumlahKalimat = jumlahKalimat;
    }

    public int getJumlahParagraf() {
        return jumlahParagraf;
    }

    public void setJumlahParagraf(int jumlahParagraf) {
        this.jumlahParagraf = jumlahParagraf;
    }

    public int getKemunculan() {
        return kemunculan;
    }

    public void setKemunculan(int kemunculan) {
        this.kemunculan = kemunculan;
    }

    public void clear() {
        teks = "";
        kataCari = "";
        jumlahKata = 0;
        jumlahKarakter = 0;
        jumlahKalimat = 0;
        jumlahParagraf = 0;
        kemunculan = 0;
    }
}
