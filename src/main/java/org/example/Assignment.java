package org.example;

import java.util.ArrayList;
import java.util.Random;

/**
 * Class of the assignments
 * @author Angel Santiago Pita Munevar(2629291)
 */
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private ArrayList<Integer> scores;

    private static int nextId = 1;

    /**
     * Calculates the average score for the assignment
     * @return the average of the assignment
     */
    public double calcAssignmentAvg() {
        double adv = 0;

        for (int score : scores) {
            adv += score;
        }

        return adv / scores.size();
    }

    /**
     * Generates random scores for all students in an assignment
     */
    public void generateRandomScore() {
        Random random = new Random();

        for (int i = 0; i < scores.size(); i++) {
            int randomNum = random.nextInt(0, 11);

            int score;

            if (randomNum == 0) {
                score = random.nextInt(0, 60);
            }  else if (randomNum <= 2) {
                score = random.nextInt(60, 70);
            } else if (randomNum <= 4) {
                score = random.nextInt(70, 80);
            } else if (randomNum <= 8) {
                score = random.nextInt(80, 90);
            } else {
                score = random.nextInt(90, 101);
            }

            scores.set(i, score);
        }
    }
}
