package com.example.demo.service.impl;

import com.example.demo.dto.request.BorrowCreateDTO;
import com.example.demo.entity.Borrow;
import com.example.demo.repository.BorrowRepository;
import com.example.demo.service.BorrowService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BorrowServiceImpl implements BorrowService {

    private final BorrowRepository borrowRepository;

    @Override
    public String createBorrow(BorrowCreateDTO dto) {
        Borrow borrow = Borrow.builder()
                .username(dto.getUsername())
                .bookId(dto.getBookId())
                .build();

        borrowRepository.save(borrow);
        return "Tạo phiếu mượn thành công";
    }
}