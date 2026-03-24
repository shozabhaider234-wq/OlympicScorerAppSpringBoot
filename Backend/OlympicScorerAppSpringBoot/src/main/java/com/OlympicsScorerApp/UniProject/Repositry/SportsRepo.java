package com.OlympicsScorerApp.UniProject.Repositry;

import com.OlympicsScorerApp.UniProject.Model.Sports;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SportsRepo extends JpaRepository<Sports,Integer> {
    List<Sports> findBysportName(String name);
}
