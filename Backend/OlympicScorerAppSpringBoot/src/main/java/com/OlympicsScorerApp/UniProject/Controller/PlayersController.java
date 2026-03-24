package com.OlympicsScorerApp.UniProject.Controller;


import com.OlympicsScorerApp.UniProject.Model.Players;
import com.OlympicsScorerApp.UniProject.Service.PlayersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/players")
public class PlayersController {

    @Autowired
    PlayersService playersService;

    public PlayersController(PlayersService playersService) {
        this.playersService = playersService;
    }

    @PostMapping("/addplayer")
    public ResponseEntity<String> addPlayer(@RequestBody Players player){
        return playersService.addPlayer(player);
    }
    @GetMapping("/getallplayer")
    public ResponseEntity<List<Players>> getAllPlayers(){
        return playersService.getAllPlayers();
    }
    @GetMapping("/getbyname")
    public ResponseEntity<List<Players>> getPlayersByName(@RequestParam String name){
        return playersService.getPlayersByName(name);
    }

    @PutMapping("/updateplayer")
    public ResponseEntity<String> updatePlayer(@RequestBody Players player){
        return  playersService.updatePlayer(player);
    }
    @DeleteMapping("/deleteplayer/{id}")
    public ResponseEntity<String> deletePlayerById(@PathVariable int id){
        return playersService.deletePlayerById(id);
    }

    @GetMapping("getbyid/{id}")
    public ResponseEntity<Players> getPlayerById(@PathVariable int id){
        return playersService.getPlayerById(id);
    }
    @GetMapping("findplayer")
    public ResponseEntity<List<Players>> getPlayersByNameAndId(@RequestParam String name, @RequestParam int id){
        return playersService.getPlayersByNameAndId(id,name);
    }

}
