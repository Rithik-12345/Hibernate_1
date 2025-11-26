package org.example;

import jakarta.persistence.*;

@Entity
@Table(name = "alien_table")
public class Alien{
    @Id
    public int aid;
    //@Transient
    private String aname;
    @Column(name = "alien_color")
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
}