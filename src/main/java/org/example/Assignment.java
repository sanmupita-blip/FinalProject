package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Random;

/**
 * Class of the assignments
 * @author Angel Santiago Pita Munevar(2629291)
 */
@EqualsAndHashCode
@Getter
@Setter
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private ArrayList<Integer> scores;

    private static int nextId = 1;

    public Assignment(String assignmentName, double weight, ArrayList<Integer> scores) {
        this.assignmentId = String.format("Assignment%02d", nextId++);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = scores;
    }

    /**
     * Calculates the average score for the assignment
     * @return the average of the assignment
     */
    public double calcAssignmentAvg() {
        double avg = 0;

        if (scores == null || scores.isEmpty()) {
            return Double.NaN;
        }

        for (int score : scores) {
            avg += score;
        }

        return avg / scores.size();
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

    @Override
    public String toString() {
        return "Assignment{" +
                "assignmentId='" + assignmentId + '\'' +
                ", assignmentName='" + assignmentName + '\'' +
                ", weight=" + weight +
                '}';
    }

}
