package com.projectForTestMocks.persistence.repository;

import com.projectForTestMocks.persistence.Player;

import java.util.List;

public interface IPlayerRepository {
    List<Player> findAll ();
    Player findById (Long id);
    void savePlayer (Player player);
    void deleteById (Long id);
}
