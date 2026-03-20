package edu.cs3330.campusquest;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        QuestBoard board = new QuestBoard();

        Student s1 = new Student("Tyler");
        Student s2 = new Student("Logan");
        Student s3 = new Student("Mia");
        Student s4 = new Student("Tyler"); // duplicate

        Set<Student> set = new HashSet<>();
        set.add(s1);
        set.add(s2);
        set.add(s3);
        set.add(s4);

        System.out.println("students in set: " + set.size());
        for(Student s : set){
            System.out.println(s);
        }

        Quest q1 = new EventCheckInQuest(1,"fair",10,"fair");
        Quest q2 = new EventCheckInQuest(2,"expo",15,"expo");

        Quest q3 = new VolunteerQuest(3,"food bank",5,3);
        Quest q4 = new VolunteerQuest(4,"cleanup",4,2);

        Quest q5 = new StreakQuest(5,"study",8,3);
        Quest q6 = new StreakQuest(6,"workout",10,5);

        board.addQuest(q1);
        board.addQuest(q2);
        board.addQuest(q3);
        board.addQuest(q4);
        board.addQuest(q5);
        board.addQuest(q6);

        board.printAllQuests();

        board.assignQuest(s1,1);
        board.assignQuest(s1,3);
        board.assignQuest(s2,2);
        board.assignQuest(s3,5);

        board.printAssignmentsFor(s1);
        board.printAssignmentsFor(s2);
        board.printAssignmentsFor(s3);

        System.out.println("points earned:");
        System.out.println(board.completeQuest(s1,1));
        System.out.println(board.completeQuest(s1,3));
        System.out.println(board.completeQuest(s2,2));

        List<Student> list = new ArrayList<>();
        list.add(s1);
        list.add(s2);
        list.add(s3);

        System.out.println("final students:");
        RewardUtil.printAll(list);

        System.out.println("total points: " + RewardUtil.sumPoints(list));

        // fail fast test
        try{
            board.addQuest(new EventCheckInQuest(1,"dup",10,"x"));
        }catch(Exception e){
            System.out.println("error caught");
        }

        try{
            board.completeQuest(s1,1);
        }catch(Exception e){
            System.out.println("completed twice error");
        }
    }
}