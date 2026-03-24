package com.OlympicsScorerApp.UniProject.Controller;

import com.OlympicsScorerApp.UniProject.Model.Sports;
import com.OlympicsScorerApp.UniProject.Service.SportsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sports")
public class SportsController {

    @Autowired
    SportsService sportsService;

    public SportsController(SportsService sportsService) {
        this.sportsService = sportsService;
    }

    @GetMapping("/allsports")
    public ResponseEntity<List<Sports>> allGames(){
        return sportsService.getallSports();
    }
    @PostMapping("/addsports")
    public ResponseEntity<String> addSport(@RequestBody Sports sport){
        return sportsService.addSport(sport);
    }
    @GetMapping("/search/{name}")
    public ResponseEntity<List<Sports>> getSportByName(@PathVariable String name){
      return sportsService.getSportByName(name);
    };

}
