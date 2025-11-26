package org.example;

import jakarta.persistence.*;

@Entity

public class Alien1 {
    @Id
    public int aid;
    //@Transient
    private String aname;

    private String color;

    public int getaid() {
        return aid;
    }

    public void setaid(int aid) {
        this.aid = aid;
    }

    public String getAname() {
        return aname;
    }

    public void setAname(String aname) {
        this.aname = aname;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return "Alien1{" +
                "aid=" + aid +
                ", aname='" + aname + '\'' +
                ", color='" + color + '\'' +
                '}';
    }
}
