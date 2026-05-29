package com.example.hncnnt3letrungdong_05.service.impl;

import com.example.hncnnt3letrungdong_05.dto.CarRequesDTO;
import com.example.hncnnt3letrungdong_05.dto.CarResponseDTO;
import com.example.hncnnt3letrungdong_05.entity.Car;
import com.example.hncnnt3letrungdong_05.repository.CarRepository;
import com.example.hncnnt3letrungdong_05.service.CarService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CarServiceImpl implements CarService {
    private final CarRepository carRepository;

    @Override
    public Page<CarResponseDTO> findAll(Pageable pageable){
        return carRepository.findAll(pageable).map(this::mapToResponse);
    }

    @Override
    public CarResponseDTO create(CarRequesDTO carDTO){
        Car car = new Car();
        car.setBrand(carDTO.getBrand());
        car.setModel(carDTO.getModel());
        car.setPrice(carDTO.getPrice());
        Car saved= carRepository.save(car);
        return mapToResponse(saved);
    }

    @Override
    public CarResponseDTO putUpdate(Long id, CarRequesDTO CarDTO) {
        return null;
    }

    @Override
    public CarResponseDTO patchUpdate(Long id, CarRequesDTO carDTO) {
        return null;
    }

    @Transactional
    @Override
    public CarResponseDTO putUpdate(Long id, CarResponseDTO carDTO){
        Car car = carRepository.findById(id).orElse(null);
        car.setBrand(carDTO.getBrand());
        car.setModel(carDTO.getModel());
        car.setPrice(carDTO.getPrice());
        Car saved = carRepository.save(car);
        return mapToResponse(saved);
    }

    @Override
    public CarResponseDTO patchUpdate(Long id, CarResponseDTO carDTO){
        Car car = carRepository.findById(id).orElse(null);
        if (carDTO.getBrand() != null){
            car.setBrand(carDTO.getBrand());
        }
        if (carDTO.getModel() != null){
            car.setModel(carDTO.getModel());
        }
        if (carDTO.getPrice() != 0){
            car.setPrice(carDTO.getPrice());
        }
        Car saved = carRepository.save(car);
        return mapToResponse(saved);
    }
    @Override
    public void delete(Long id){
        Car car = carRepository.findById(id).orElse(null);
        carRepository.delete(car);
    }


    public CarResponseDTO mapToResponse(Car car) {
        CarResponseDTO carResponseDTO = new CarResponseDTO();
        carResponseDTO.setId(car.getId());
        carResponseDTO.setModel(car.getModel());
        carResponseDTO.setBrand(car.getBrand());
        carResponseDTO.setPrice(car.getPrice());
        return carResponseDTO;
    }
}
