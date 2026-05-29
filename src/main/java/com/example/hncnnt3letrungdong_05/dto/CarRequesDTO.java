package com.example.hncnnt3letrungdong_05.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CarRequesDTO {
    @NotEmpty
    private String model;
    @NotEmpty
    private String brand;
    @NotNull
    private Integer price;

}
