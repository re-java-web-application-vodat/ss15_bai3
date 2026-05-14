package com.ss15_01.service;



import com.ss15_01.entity.Order;
import com.ss15_01.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public Page<Order> getOrders(
            Long userId,
            int page,
            int size,
            String status,
            String sortBy,
            String direction
    ) {

        // ===== Bẫy 1: page âm =====
        if (page < 0) {
            page = 0;
        }

        // ===== Bẫy 2: sortBy không hợp lệ =====
        List<String> validSortFields = List.of(
                "createdAt",
                "totalPrice"
        );

        if (!validSortFields.contains(sortBy)) {
            sortBy = "createdAt";
        }

        // direction
        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Order> orderPage;

        if (status != null && !status.equalsIgnoreCase("ALL")) {
            orderPage = orderRepository.findByUserIdAndStatus(
                    userId,
                    status,
                    pageable
            );
        } else {
            orderPage = orderRepository.findByUserId(
                    userId,
                    pageable
            );
        }

        // ===== Bẫy page vượt tổng số trang =====
        if (page >= orderPage.getTotalPages()
                && orderPage.getTotalPages() > 0) {

            pageable = PageRequest.of(
                    orderPage.getTotalPages() - 1,
                    size,
                    sort
            );

            if (status != null && !status.equalsIgnoreCase("ALL")) {
                orderPage = orderRepository.findByUserIdAndStatus(
                        userId,
                        status,
                        pageable
                );
            } else {
                orderPage = orderRepository.findByUserId(
                        userId,
                        pageable
                );
            }
        }

        return orderPage;
    }
}