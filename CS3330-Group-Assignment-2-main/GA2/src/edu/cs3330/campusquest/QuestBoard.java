package edu.cs3330.campusquest;

import java.util.*;

public class QuestBoard {

    private Map<Integer, Quest> quests = new HashMap<>();
    private Map<Student, List<Quest>> map = new HashMap<>();

    public void addQuest(Quest q){
        if(q == null) throw new IllegalArgumentException();

        if(quests.containsKey(q.getId())){
            throw new IllegalArgumentException();
        }

        quests.put(q.getId(), q);
    }

    public Quest findQuest(int id){
        return quests.get(id);
    }

    public void assignQuest(Student s, int id){
        if(s == null) throw new IllegalArgumentException();

        Quest q = quests.get(id);
        if(q == null) throw new IllegalArgumentException();

        List<Quest> list = map.get(s);

        if(list == null){
            list = new ArrayList<>();
            map.put(s, list);
        }

        // don't assign same quest twice
        for(Quest x : list){
            if(x.getId() == id){
                throw new IllegalStateException();
            }
        }

        list.add(q);
    }

    public int completeQuest(Student s, int id){
        if(s == null) throw new IllegalArgumentException();

        List<Quest> list = map.get(s);
        if(list == null) throw new IllegalArgumentException();

        for(Quest q : list){
            if(q.getId() == id){
                return q.completeFor(s);
            }
        }

        throw new IllegalArgumentException();
    }

    public void printAllQuests(){
        System.out.println("All quests:");
        for(Quest q : quests.values()){
            System.out.println(q);
        }
    }

    public void printAssignmentsFor(Student s){
        System.out.println("Assignments for " + s.getName());

        List<Quest> list = map.get(s);

        if(list == null || list.size() == 0){
            System.out.println("none");
            return;
        }

        for(Quest q : list){
            System.out.println(q);
        }
    }
}