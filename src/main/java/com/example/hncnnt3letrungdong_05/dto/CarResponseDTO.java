package com.example.hncnnt3letrungdong_05.dto;

import lombok.Data;

@Data
public class CarResponseDTO  {
    private Long id;
    private String model;
    private String brand;
    private Integer price;
    private boolean is_deleted;

}
