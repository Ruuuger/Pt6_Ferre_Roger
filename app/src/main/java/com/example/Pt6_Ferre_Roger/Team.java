package com.example.Pt6_Ferre_Roger;

public class Team {
    private String name;
    private String code;

    public Team() {
    }

    public Team(String name, String code) {
        this.name = name;
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}
