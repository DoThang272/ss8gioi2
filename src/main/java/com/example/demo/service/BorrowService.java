package com.example.demo.service;

import com.example.demo.dto.request.BorrowCreateDTO;

public interface BorrowService {
    String createBorrow(BorrowCreateDTO dto);
}