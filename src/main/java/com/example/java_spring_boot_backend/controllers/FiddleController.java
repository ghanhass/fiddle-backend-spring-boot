package com.example.java_spring_boot_backend.controllers;

import com.example.java_spring_boot_backend.dto.FiddleDto;
import com.example.java_spring_boot_backend.dto.PageDto;
import com.example.java_spring_boot_backend.dto.ResponseDto;
import com.example.java_spring_boot_backend.models.FiddleData;
import com.example.java_spring_boot_backend.services.FiddleService;
import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.sql.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

//@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/fiddle")
public class FiddleController {
    /********************/
    @Autowired
    FiddleService fiddleService;

    @RequestMapping(method = RequestMethod.GET, params = "/health")
    public ResponseEntity<String> healthCall(){
        return ResponseEntity.status(HttpStatus.OK).body("ok");
    }

    @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity<ResponseDto> getFiddleList(@RequestParam(value = "page")Integer pageNumber){
        ResponseDto response;
        try {
            Page<FiddleDto> fiddlesPage = fiddleService.getFiddleList2(pageNumber - 1);

            PageDto page = new PageDto(pageNumber, fiddlesPage.getTotalPages());

            response = new ResponseDto(fiddlesPage.getContent(), "ok", fiddlesPage.getTotalElements(), true, page);
            return ResponseEntity.status(HttpStatus.OK).body(response);
        }
        catch (Exception e){
            response = new ResponseDto(new ArrayList<>(), "Error getting Fiddles list", 0, false, null);
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body(response);
        }

    }

    @GetMapping("{id}")
    public ResponseEntity<ResponseDto> getFiddle(@PathVariable Long id){
        ResponseDto response;
        try {
            Optional<FiddleData> fiddleDataOptional = fiddleService.getFiddle(id);
            if(fiddleDataOptional.get() != null){
                //System.out.println("getFiddle here A");
                FiddleDto fiddle = new FiddleDto(fiddleDataOptional.get());
                ArrayList<FiddleDto> result = new ArrayList<>();
                result.add(fiddle);
                response = new ResponseDto(result, "ok", 1, true, null);
                return ResponseEntity.status(HttpStatus.OK).body(response);
            }
            else{
                //System.out.println("getFiddle here B");
                response = new ResponseDto(new ArrayList<>() , "Fiddle not found", 0, false, null);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        }
        catch (Exception e){
            //System.out.println("getFiddle here C");
            response = new ResponseDto(null, e.getMessage(), 0, false, null);
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body(response);
        }

    }

    @PostMapping
    public ResponseEntity<ResponseDto> saveFiddle(@RequestBody FiddleDto fiddle){
        
        ResponseDto responseDto;
        try{
            FiddleDto newFiddle = this.fiddleService.saveFiddle(fiddle);
            ArrayList<FiddleDto> result = new ArrayList<>();
            result.add(newFiddle);
            responseDto = new ResponseDto(result, "ok", 1, true, null);
            return ResponseEntity.status(HttpStatus.OK).body(responseDto);
        }
        catch(Exception e){
            responseDto = new ResponseDto(new ArrayList<>(), "Error saving fiddle", 0, false, null);
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body(responseDto);
        }
    }
}
