package com.exam.model;

import java.util.Set;

public class Promotion {
    private Set<String> groupes;


    public Promotion() {
    }


    public Promotion(Set<String> groupes) {
        this.groupes = groupes;
    }


    public Set<String> getGroupes() {
        return groupes;
    }

    public void setGroupes(Set<String> groupes) {
        this.groupes = groupes;
    }

    @Override
    public String toString() {
        return "Promotion{" +
                "groupes=" + groupes +
                '}';
    }
}
