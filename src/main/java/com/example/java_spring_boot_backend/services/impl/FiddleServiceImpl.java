package com.example.java_spring_boot_backend.services.impl;

import com.example.java_spring_boot_backend.dto.FiddleDto;
import com.example.java_spring_boot_backend.models.FiddleData;
import com.example.java_spring_boot_backend.repositories.FiddleRepository;
import com.example.java_spring_boot_backend.services.FiddleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class FiddleServiceImpl implements FiddleService {

    @Autowired
    FiddleRepository fiddleRepository;

    @Override
    public Optional<FiddleData> getFiddle(Long id) {
        Optional<FiddleData> fiddleOptional = fiddleRepository.findById(id);

        return fiddleOptional;
    }

    @Override
    public FiddleDto saveFiddle(FiddleDto fiddleObj) {
        FiddleData fiddleModel = new FiddleData(fiddleObj);
        return new FiddleDto(this.fiddleRepository.save(fiddleModel));
    }

    public List<FiddleDto> getFiddleList(){
        List<FiddleData> fiddleList = fiddleRepository.findAll();
        List<FiddleDto> fiddleDtoList = new ArrayList<>();

        fiddleList.forEach(fiddle -> {
            fiddleDtoList.add(new FiddleDto(fiddle));
        });

        return fiddleDtoList;
    }
}
