package com.example.calculatorservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class BoxResponse {

    private String message;
    private int height;
    private int width;
    private int area;
    private int perimeter;
    private boolean isSquared;

    public BoxResponse(String message, int height, int width) {
        this.area = height * width;
        this.message = message;
        this.height = height;
        this.width = width;
    }

    public BoxResponse(String message, int height, int width, int area, int perimeter, boolean isSquared) {
        this.message = message;
        this.height = height;
        this.width = width;
        this.area = area;
        this.perimeter = perimeter;
        this.isSquared = isSquared;
    }
}
