package com.example.calculatorservice.controller;


import com.example.calculatorservice.model.Box;
import com.example.calculatorservice.model.BoxResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/calculate")
public class CalculationController {

    private static final Logger logger = LogManager.getLogger(CalculationController.class);

    @PostMapping
    public ResponseEntity<BoxResponse> calculate(@RequestBody Box box){

        logger.info("inside calculate method, from calculator service");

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
