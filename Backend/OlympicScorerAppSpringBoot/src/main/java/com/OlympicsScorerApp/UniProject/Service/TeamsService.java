package com.OlympicsScorerApp.UniProject.Service;

import com.OlympicsScorerApp.UniProject.Model.Teams;
import com.OlympicsScorerApp.UniProject.Repositry.TeamsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TeamsService {

    @Autowired
    TeamsRepo teamsRepo;

    public TeamsService(TeamsRepo teamsRepo) {
        this.teamsRepo = teamsRepo;
    }

    public ResponseEntity<List<Teams>> getAllTeams(){
       try{
           return new ResponseEntity<>(teamsRepo.findAll(), HttpStatus.OK);
       } catch (Exception e) {
           e.printStackTrace();
       }
       return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
   }

    public ResponseEntity<String> addTeam(Teams team) {
        try{
            teamsRepo.save(team);
            return new ResponseEntity<>("Success",HttpStatus.CREATED);
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>("failed",HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Teams>> getTeamsByName(String name) {
        try{
            return new ResponseEntity<>(teamsRepo.findByteamName(name), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<Teams> getTeamById(int id) {
        try {
            Teams team = teamsRepo.findById(id).orElse(null);

            if(team == null){
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

            return new ResponseEntity<>(team, HttpStatus.OK);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> updateTeamName(int id,String name) {
        try {
            Teams team = teamsRepo.findById(id).orElse(null);

            if (team == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            team.setTeamName(name);
            teamsRepo.save(team);

            return new ResponseEntity<>("success", HttpStatus.CREATED);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> deleteTeamById(int id) {
        try {
            Teams team = teamsRepo.findById(id).orElse(null);

            if (team == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            teamsRepo.deleteById(id);
            return new ResponseEntity<>("success", HttpStatus.OK);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
}
