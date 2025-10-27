package controller;

public class KataController {

    public int hitungKata(String teks) {
        if (teks.trim().isEmpty()) return 0;
        String[] kata = teks.trim().split("\\s+");
        return kata.length;
    }

    public int hitungKarakter(String teks) {
        return teks.replaceAll("\\s", "").length();
    }

    public int hitungKalimat(String teks) {
        if (teks.trim().isEmpty()) return 0;
        String[] kalimat = teks.split("[.!?]+");
        int count = 0;
        for (String k : kalimat) {
            if (!k.trim().isEmpty()) count++;
        }
        return count;
    }

    public int hitungParagraf(String teks) {
        if (teks.trim().isEmpty()) return 0;
        String[] paragraf = teks.split("(\\r?\\n)+");
        int count = 0;
        for (String p : paragraf) {
            if (!p.trim().isEmpty()) count++;
        }
        return count;
    }

    public int cariKemunculan(String teks, String kataCari) {
        if (kataCari.trim().isEmpty()) return 0;
        String[] kata = teks.split("\\s+");
        int count = 0;
        for (String k : kata) {
            if (k.equalsIgnoreCase(kataCari)) count++;
        }
        return count;
    }
}
