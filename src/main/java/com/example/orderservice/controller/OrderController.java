package com.example.orderservice.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.example.orderservice.dto.OrderRequestDTO;
import com.example.orderservice.dto.OrderResponseDTO;
import com.example.orderservice.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

	private final OrderService orderService;

	public OrderController(OrderService orderService) {
		this.orderService = orderService;
	}

	@PostMapping
	public OrderResponseDTO createOrder(@RequestBody OrderRequestDTO dto) {
		return orderService.createOrder(dto);
	}

	@GetMapping("/{id}")
	public OrderResponseDTO getOrderById(@PathVariable Long id) {
		return orderService.getOrderById(id);
	}

	@GetMapping
	public List<OrderResponseDTO> getAllOrders() {
		return orderService.getAllOrders();
	}

	@DeleteMapping("/{id}")
	public String deleteOrder(@PathVariable Long id) {
		orderService.deleteOrder(id);
		return "Order with id " + id + " deleted successfully!";
	}
}
