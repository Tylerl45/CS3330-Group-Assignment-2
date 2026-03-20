package edu.cs3330.campusquest;

import java.util.List;

public class RewardUtil {

    public static <T> void printAll(List<T> items){
        for(T x : items){
            System.out.println(x);
        }
    }

    public static int sumPoints(List<? extends Student> students){
        int total = 0;

        for(Student s : students){
            total += s.getPoints();
        }

        return total;
    }
}