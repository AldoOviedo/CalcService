package com.example.calculatorservice.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Box {

    @JsonProperty("height")
    private int height;

    @JsonProperty("width")
    private int width;
}
