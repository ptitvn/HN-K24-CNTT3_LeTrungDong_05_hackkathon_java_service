package com.example.hncnnt3letrungdong_05.controller;

import com.example.hncnnt3letrungdong_05.dto.CarRequesDTO;
import com.example.hncnnt3letrungdong_05.dto.CarResponseDTO;
import com.example.hncnnt3letrungdong_05.repository.CarRepository;
import com.example.hncnnt3letrungdong_05.service.CarService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/cars")
@RequiredArgsConstructor
public class CarController {
    private final CarService carService;

    @GetMapping
    public ResponseEntity<Page<CarResponseDTO>> getAllCars(@RequestParam(value = "page", defaultValue = "0" ) int page,
                                                           @RequestParam(value = "size", defaultValue = "3") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return  ResponseEntity.ok(carService.findAll(pageable));
    }

    @PostMapping
    public ResponseEntity<CarResponseDTO> create(@Valid @RequestBody CarRequesDTO carDTO) {
        return new  ResponseEntity<>(carService.create(carDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CarResponseDTO> put(@PathVariable Long id, @Valid @RequestBody CarRequesDTO carDTO){
        return new ResponseEntity<>(carService.putUpdate(id, carDTO), HttpStatus.OK);
    }

    @PatchMapping ("/{id}")
    public ResponseEntity<CarResponseDTO> patch(@PathVariable Long id,  @RequestBody CarRequesDTO carDTO){
        return new ResponseEntity<>(carService.patchUpdate(id, carDTO), HttpStatus.OK);
    }
    @DeleteMapping
    public ResponseEntity<CarResponseDTO> delete(@PathVariable Long id){
        carService.delete(id);
        return new ResponseEntity<>(new CarResponseDTO(), HttpStatus.OK);
    }

}
