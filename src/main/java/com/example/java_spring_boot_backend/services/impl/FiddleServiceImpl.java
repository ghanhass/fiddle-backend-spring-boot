package com.example.java_spring_boot_backend.services.impl;

import com.example.java_spring_boot_backend.dto.FiddleDto;
import com.example.java_spring_boot_backend.models.FiddleData;
import com.example.java_spring_boot_backend.repositories.FiddleRepository;
import com.example.java_spring_boot_backend.services.FiddleService;
import lombok.extern.slf4j.Slf4j;
import org.apache.logging.log4j.Logger;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class FiddleServiceImpl implements FiddleService {

    //@Autowired //dependency injection using constructor is recommended
    private final FiddleRepository fiddleRepository;
    public FiddleServiceImpl(FiddleRepository fiddleRepository){
        this.fiddleRepository = fiddleRepository;
    }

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

    public List<FiddleDto> getFiddleList(Integer page){

        List<FiddleData> fiddleList = fiddleRepository.findAll();
        List<FiddleDto> fiddleDtoList = new ArrayList<>();

        fiddleList.forEach(fiddle -> {
            fiddleDtoList.add(new FiddleDto(fiddle));
        });

        return fiddleDtoList;
    }

    public Page<FiddleDto> getFiddleList2(Integer page){
        try{
            Pageable pageable = PageRequest.of(page, 10);

            Page<FiddleData> fiddlesListPage = fiddleRepository.findAll(pageable);

            Page<FiddleDto> fiddleDtoList = fiddlesListPage.map(fiddleData -> {
                return new FiddleDto(fiddleData);
            });

            return fiddleDtoList;
        }
        catch(Exception e){
            return null;
        }
    }
}
