package controller;

import model.KataModel;

public class KataController {

    private KataModel model;

    public KataController(KataModel model) {
        this.model = model;
    }

    public void prosesHitung() {
        String teks = model.getTeks();

        model.setJumlahKata(hitungKata(teks));
        model.setJumlahKarakter(hitungKarakter(teks));
        model.setJumlahKalimat(hitungKalimat(teks));
        model.setJumlahParagraf(hitungParagraf(teks));
        model.setKemunculan(cariKemunculan(teks, model.getKataCari()));
    }

    public int hitungKata(String teks) {
        if (teks.trim().isEmpty()) return 0;
        return teks.trim().split("\\s+").length;
    }

    public int hitungKarakter(String teks) {
        return teks.replaceAll("\\s", "").length();
    }

    public int hitungKalimat(String teks) {
        if (teks.trim().isEmpty()) return 0;
        String[] kalimat = teks.split("[.!?]+");
        int count = 0;
        for (String k : kalimat) if (!k.trim().isEmpty()) count++;
        return count;
    }

    public int hitungParagraf(String teks) {
        if (teks.trim().isEmpty()) return 0;
        String[] paragraf = teks.split("(\\r?\\n)+");
        int count = 0;
        for (String p : paragraf) if (!p.trim().isEmpty()) count++;
        return count;
    }

    public int cariKemunculan(String teks, String kataCari) {
        if (kataCari.trim().isEmpty()) return 0;
        String[] kata = teks.split("\\s+");
        int count = 0;
        for (String k : kata)
            if (k.equalsIgnoreCase(kataCari)) count++;
        return count;
    }

    public void clearModel() {
        model.clear();
    }
}
