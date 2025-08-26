package com.projectForTestMocks.persistence;

//clase dto
public class Player {

    private Long id;
    private String name;
    private String team;
    private String position;

    public Player(Long id, String name, String team, String position) {
        this.id = id;
        this.name = name;
        this.team = team;
        this.position = position;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTeam() {
        return team;
    }

    public void setTeam(String team) {
        this.team = team;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }



    public String toString (){
        return "ID: " + this.getId() + "\n" +
                "NOMBRE JUGDOR=" + this.name + "\n" +
                "EQUIPO=" + this.team + "\n" +
                "POSICION=" + this.position;
    }
}
