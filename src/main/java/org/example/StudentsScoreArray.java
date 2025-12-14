package org.example;

public class StudentsScoreArray {
        void studentsScoreMoreThen75(){
        int [] studentsScore = {68,87,92,77,100,98,94,75};
        for (int i = 0; i < studentsScore.length; i++) {
            if (studentsScore[i] > 75) {
                System.out.println(studentsScore[i]);
            }
        }
    }

}
