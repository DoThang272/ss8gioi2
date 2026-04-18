package com.example.demo.controller;

import com.example.demo.dto.request.BorrowCreateDTO;
import com.example.demo.service.BorrowService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/borrows")
@RequiredArgsConstructor
public class BorrowController {

    private final BorrowService borrowService;

    @PostMapping
    public ResponseEntity<?> createBorrow(@Valid @RequestBody BorrowCreateDTO dto) {
        return new ResponseEntity<>(borrowService.createBorrow(dto), HttpStatus.CREATED);
    }
}