package com.OlympicsScorerApp.UniProject.Service;

import com.OlympicsScorerApp.UniProject.Model.Sports;
import com.OlympicsScorerApp.UniProject.Repositry.SportsRepo;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

@Service
public class SportsService {

    @Autowired
    SportsRepo sportsRepo;

    public SportsService(SportsRepo sportsRepo) {
        this.sportsRepo = sportsRepo;
    }

    public ResponseEntity<List<Sports>> getallSports(){
      try{
          return new ResponseEntity<>(sportsRepo.findAll(), HttpStatus.OK);
      } catch (Exception e) {
          e.printStackTrace();
      }
      return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
  }

    public ResponseEntity<String> addSport(Sports sport) {
        try{
            sportsRepo.save(sport);
            return new ResponseEntity<>("Success",HttpStatus.CREATED);
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>("failed",HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Sports>> getSportByName(String name) {
        try{
            return new ResponseEntity<>(sportsRepo.findBysportName(name), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
    }
}
