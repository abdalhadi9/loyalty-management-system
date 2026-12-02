package com.abdalhadi9.loyalty_management_system.controller;

import com.abdalhadi9.loyalty_management_system.dto.PointsRequest;
import com.abdalhadi9.loyalty_management_system.entity.PointsTransaction;
import com.abdalhadi9.loyalty_management_system.service.PointsService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers/{customerId}/points")
public class PointsController {
    private final PointsService pointsService;

    public PointsController(PointsService pointsService) {
        this.pointsService = pointsService;
    }
    @PostMapping("/earn")
    public ResponseEntity<PointsTransaction> earnPoints(
            @PathVariable Long customerId,
            @Valid @RequestBody PointsRequest request){
        PointsTransaction transaction=pointsService.earnPoints(customerId, request.points(), request.description());
        return ResponseEntity.status(HttpStatus.CREATED).body(transaction);
    }
    @PostMapping("/redeem")
    public ResponseEntity<PointsTransaction> redeemPoints(
            @PathVariable Long customerId,
            @Valid @RequestBody PointsRequest request){
        PointsTransaction transaction=pointsService.redeemPoints(customerId, request.points(), request.description());
        return ResponseEntity.status(HttpStatus.CREATED).body(transaction);
    }
}
