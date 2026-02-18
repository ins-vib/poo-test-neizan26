package org.daw1.eltest;

import java.util.ArrayList;
import java.util.Scanner;

public class ElTest {

    public static void main(String[] args) {

        ArrayList<Pregunta> preguntes = inicialitzarPreguntes();
        Test test = new Test(preguntes);
        Scanner sc = new Scanner(System.in);

        boolean finalitzar = false;

        while (!finalitzar) {

            System.out.println("\nPregunta " + (test.getNumeroPregunta() + 1) + ". "
                    + test.getEnunciatPreguntaActual());

            String[] opcions = test.getRespostesPreguntaActual();
            for (int i = 0; i < opcions.length; i++) {
                System.out.println((i + 1) + ". " + opcions[i]);
            }

            System.out.println("Tria: (1)Endarrera (2)Respondre (3)Endavant (4)Finalitzar");
            int opcio = sc.nextInt();

            switch (opcio) {

                case 1:
                    test.anarEndarrera();
                    break;

                case 2:
                    System.out.print("Resposta: ");
                    int resposta = sc.nextInt();
                    test.respondre(resposta - 1);
                    test.anarEndavant();
                    break;

                case 3:
                    test.anarEndavant();
                    break;

                case 4:
                    finalitzar = true;
                    break;
            }
        }

        System.out.println("\nNota final: " + test.solucionarTest());
        sc.close();
    }

    public static ArrayList<Pregunta> inicialitzarPreguntes() {

        ArrayList<Pregunta> preguntes = new ArrayList<>();

        preguntes.add(new Pregunta("Qui va pintar el Guernica",
                new String[] { "Velàzquez", "Goya", "Picasso" }, 2));

        preguntes.add(new Pregunta("Qui va escriure Alicia al país de les meravelles",
                new String[] { "Grimm", "Stevenson", "Carrol" }, 2));

        preguntes.add(new Pregunta("Quina és la magnitud que relaciona espai i temps",
                new String[] { "velocitat", "temperatura", "pes" }, 0));

        preguntes.add(new Pregunta("Si el radi és 4, el diàmetre és",
                new String[] { "4", "8", "12", "14" }, 1));

        preguntes.add(new Pregunta("Quants segons té 1 hora",
                new String[] { "420", "760", "3600" }, 2));

        return preguntes;
    }
}