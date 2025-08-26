package com.projectForTestMocks;

import com.projectForTestMocks.persistence.Player;

import java.util.List;

public class DataProvider {
    public static List<Player> playerListMock (){
        return List.of(
                new Player(1L,"Kevin","BARCA","DELANTERO"),
                new Player(2L,"Alexis","REAL","PORTERO"),
                new Player(3L,"Najera","JUVE","MEDICO"),
                new Player(4L,"Abrego","MTY","BANCA")
        );
    }
    public static Player playerMock(Long id){
        for(Player player: playerListMock()){
            if(player.getId() == id) return player;
        }
        throw new RuntimeException("No existe!!");
    }
    public static Player newPlayer(){
        return new Player(5L,"Freya","rrr","ddd");
    }
}
