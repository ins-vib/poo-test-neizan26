package org.daw1.eltest;

import java.util.ArrayList;

public class Test {

    private ArrayList<Pregunta> preguntes;
    private int[] respostesUsuari;
    private int numPregunta;

    public Test(ArrayList<Pregunta> preguntes) {
        this.preguntes = preguntes;
        this.respostesUsuari = new int[preguntes.size()];
        for (int i = 0; i < respostesUsuari.length; i++) {
            respostesUsuari[i] = -1;
        }
        this.numPregunta = 0;
    }

    public String getEnunciatPreguntaActual() {
        return preguntes.get(numPregunta).getEnunciat();
    }

    public String[] getRespostesPreguntaActual() {
        return preguntes.get(numPregunta).getRespostes();
    }

    public int getNumeroPregunta() {
        return numPregunta;
    }

    public void respondre(int resposta) {
        respostesUsuari[numPregunta] = resposta;
    }

    public boolean anarEndavant() {
        if (numPregunta < preguntes.size() - 1) {
            numPregunta++;
            return true;
        }
        return false;
    }

    public boolean anarEndarrera() {
        if (numPregunta > 0) {
            numPregunta--;
            return true;
        }
        return false;
    }

    public double solucionarTest() {
        double nota = 0;
        double puntsPregunta = 10.0 / preguntes.size();

        for (int i = 0; i < preguntes.size(); i++) {
            if (respostesUsuari[i] == preguntes.get(i).getCorrecta()) {
                nota += puntsPregunta;
            } else if (respostesUsuari[i] != -1) {
                int numRespostes = preguntes.get(i).getRespostes().length;
                nota -= (puntsPregunta / numRespostes);
            }
        }

        if (nota < 0)
            nota = 0;

        return nota;
    }
}