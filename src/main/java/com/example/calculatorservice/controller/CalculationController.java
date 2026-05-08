package com.example.calculatorservice.controller;


import com.example.calculatorservice.model.Box;
import com.example.calculatorservice.model.BoxResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/calculate")
public class CalculationController {



    @PostMapping
    public ResponseEntity<BoxResponse> calculate(@RequestBody Box box){
        if (box.getHeight() <= 0 || box.getWidth() <= 0 ){
            return ResponseEntity.badRequest().build();
        }
        int area = box.getHeight() * box.getWidth();
        int perimeter = 2 * (box.getHeight() + box.getWidth());
        boolean isSquared = box.getHeight() == box.getHeight();
        BoxResponse calculatedBox = new BoxResponse("Calculations completed", box.getHeight(), box.getWidth(), area, perimeter, isSquared);
        return ResponseEntity.ok(calculatedBox);
    }
}
