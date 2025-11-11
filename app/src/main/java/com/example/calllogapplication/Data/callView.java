package com.example.calllogapplication.Data;

import java.io.Serializable;

public class callView implements Serializable {
    String name,number,type,date,duration;

    public callView(String name, String number, String type, String date, String duration){
        this.date = date;
        this.type = type;
        this.duration = duration;
        this.name = name;
        //this.number = "****";
        this.number = number;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getDate() {
        return this.date;
    }

    public String getDuration() {
        return this.duration;
    }

    public String getName() {
        return this.name;
    }

    public String getNumber() {
        return this.number;
    }

    public String getType() {
        return this.type;
    }
}
