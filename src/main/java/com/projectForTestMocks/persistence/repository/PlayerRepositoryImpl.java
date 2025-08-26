package com.projectForTestMocks.persistence.repository;

import com.projectForTestMocks.persistence.Player;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Repository
public class PlayerRepositoryImpl implements IPlayerRepository{

    private List<Player> playerList = new ArrayList<>(Arrays.asList(
            new Player(1L,"Kevinnnna","BARCA","DELANTERO"),
            new Player(2L,"Alexis","REAL","PORTERO"),
            new Player(3L,"Najera","JUVE","MEDICO"),
            new Player(4L,"Abrego","MTY","BANCA")
    ));


    @Override
    public List<Player> findAll() {
        System.out.println("Metodo find all real!!");
        return this.playerList;
    }

    @Override
    public Player findById(Long id) {
        return this.playerList.stream()
                .filter(player -> Objects.equals(player.getId(), id))
                .findFirst()
                .orElseThrow();
    }

    @Override
    public void savePlayer(Player player) {
        System.out.println(" Metodo save real!");
        this.playerList.add(player);
    }

    @Override
    public void deleteById(Long id) {
        System.out.println("Metodo delete by id real!");
        this.playerList = this.playerList.stream()
                .filter(player -> !Objects.equals(player.getId(), id))
                .toList();
    }
}
