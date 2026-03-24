package com.OlympicsScorerApp.UniProject.Controller;

import com.OlympicsScorerApp.UniProject.Model.Teams;
import com.OlympicsScorerApp.UniProject.Service.TeamsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/teams")
public class TeamController {

    @Autowired
    TeamsService teamsService;

    public TeamController(TeamsService teamsService) {
        this.teamsService = teamsService;
    }

    @GetMapping("/getallteams")
    public ResponseEntity<List<Teams>> getAllTeams(){
        return teamsService.getAllTeams();
    }

    @PostMapping("/addteam")
    public ResponseEntity<String> addTeam(@RequestBody Teams team){
         return teamsService.addTeam(team);
    }
    @GetMapping("/getbbyname/{name}")
    public ResponseEntity<List<Teams>> getTeamsByName(@PathVariable String name){
        return teamsService.getTeamsByName(name);

    }
    @GetMapping("/getteambyid/{id}")
    public ResponseEntity<Teams> getTeamById(@PathVariable int id){
        return teamsService.getTeamById(id);
    }

    @PutMapping("/updateteam/{id}")
    public ResponseEntity<String> updateTeamName(@PathVariable int id,@RequestParam String name){
        return teamsService.updateTeamName(id,name);
    }
    @DeleteMapping("/deleteteam/{id}")
    public ResponseEntity<String> deleteTeamById(@PathVariable int id){
        return teamsService.deleteTeamById(id);
    }
}
