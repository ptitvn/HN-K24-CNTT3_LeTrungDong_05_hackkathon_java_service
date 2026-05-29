package com.example.hncnnt3letrungdong_05.service;

import com.example.hncnnt3letrungdong_05.dto.CarRequesDTO;
import com.example.hncnnt3letrungdong_05.dto.CarResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;

public interface CarService {
    Page<CarResponseDTO> findAll(Pageable pageable);

    CarResponseDTO create(CarRequesDTO carDTO);

    CarResponseDTO putUpdate(Long id, CarRequesDTO CarDTO);

    CarResponseDTO patchUpdate(Long id, CarRequesDTO carDTO);

    @Transactional
    CarResponseDTO putUpdate(Long id, CarResponseDTO carDTO);

    CarResponseDTO patchUpdate(Long id, CarResponseDTO carDTO);

    void delete(Long id);



}
