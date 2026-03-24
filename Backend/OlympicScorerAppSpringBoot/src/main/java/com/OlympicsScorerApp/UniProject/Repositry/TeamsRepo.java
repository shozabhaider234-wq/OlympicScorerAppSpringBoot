package com.OlympicsScorerApp.UniProject.Repositry;

import com.OlympicsScorerApp.UniProject.Model.Teams;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeamsRepo extends JpaRepository<Teams,Integer> {
    List<Teams> findByteamName(String name);
}
