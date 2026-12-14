package com.landandplot.real_estate.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreatePropertyRequest {
    private String title;
    private String description;
    private String propertyType;
    private String price;
    private String location;
    private String address;
    private String city;
    private String state;
    private String area;
    private String imageUrl;
}
