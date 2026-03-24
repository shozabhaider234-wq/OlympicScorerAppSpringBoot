package com.OlympicsScorerApp.UniProject.Repositry;

import com.OlympicsScorerApp.UniProject.Model.Players;
import com.OlympicsScorerApp.UniProject.Model.Sports;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlayersRepo extends JpaRepository<Players,Integer> {
    List<Players> findByplayerName(String name);

    Optional<List<Players>>findByPlayerIdAndPlayerName(int id, String name);
}
