package com.OlympicsScorerApp.UniProject.Service;

import com.OlympicsScorerApp.UniProject.Model.Players;
import com.OlympicsScorerApp.UniProject.Model.Teams;
import com.OlympicsScorerApp.UniProject.Repositry.PlayersRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PlayersService {

    @Autowired
    PlayersRepo playersRepo;

    public PlayersService(PlayersRepo playersRepo) {
        this.playersRepo = playersRepo;
    }

    public ResponseEntity<String> addPlayer(Players player) {
        try{
            playersRepo.save(player);
            return new ResponseEntity<>("Success", HttpStatus.CREATED);
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>("failed",HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Players>> getAllPlayers() {
        try{
            return new ResponseEntity<>(playersRepo.findAll(), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Players>> getPlayersByName(String name) {
        try{
            return new ResponseEntity<>(playersRepo.findByplayerName(name), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> updatePlayer(Players player) {
        try {
            Players newPlayer = playersRepo.findById(player.getPlayerId()).orElse(null);

            if(newPlayer == null){
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            newPlayer.setPlayerName(player.getPlayerName());
            newPlayer.setPlayerAge(player.getPlayerAge());
            newPlayer.setTeam(player.getTeam());

            playersRepo.save(newPlayer);
            return new ResponseEntity<>("Success",HttpStatus.OK);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> deletePlayerById(int id) {
        try {
            Players player = playersRepo.findById(id).orElse(null);

            if (player == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            playersRepo.deleteById(player.getPlayerId());
            return new ResponseEntity<>("success", HttpStatus.OK);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<Players> getPlayerById(int id) {
        try {
            Players player = playersRepo.findById(id).orElse(null);

            if (player == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(player, HttpStatus.OK);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Players>> getPlayersByNameAndId(int id,String name) {
        try {
            List<Players> players = playersRepo.findByPlayerIdAndPlayerName(id,name).orElse(null);

            if (players == null){
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(new ArrayList<>(), HttpStatus.OK);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
}
