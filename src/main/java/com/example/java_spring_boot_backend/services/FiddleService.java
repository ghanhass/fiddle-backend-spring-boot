package com.example.java_spring_boot_backend.services;

import com.example.java_spring_boot_backend.dto.FiddleDto;
import com.example.java_spring_boot_backend.models.FiddleData;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

public interface FiddleService {
    Optional<FiddleData> getFiddle(Long id);
    FiddleDto saveFiddle(FiddleDto fiddleObj);
    List<FiddleDto> getFiddleList(Integer page);
    Page<FiddleDto> getFiddleList2(Integer page);
}
