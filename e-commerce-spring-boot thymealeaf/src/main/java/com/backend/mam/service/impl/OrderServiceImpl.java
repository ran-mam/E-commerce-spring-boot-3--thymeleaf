package com.backend.mam.service.impl;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.backend.mam.model.Cart;
import com.backend.mam.model.OrderAddress;
import com.backend.mam.model.Order;
import com.backend.mam.repository.CartRepository;
import com.backend.mam.repository.OrderRepository;
import com.backend.mam.request.OrderRequest;
import com.backend.mam.service.OrderService;
import com.backend.mam.util.CommonUtil;
import com.backend.mam.util.OrderStatus;

@Service
public class OrderServiceImpl implements OrderService {

	@Autowired
	private OrderRepository orderRepository;

	@Autowired
	private CartRepository cartRepository;

	@Autowired
	private CommonUtil commonUtil;

	@Override
	public void saveOrder(Integer userid, OrderRequest orderRequest) throws Exception {

		List<Cart> carts = cartRepository.findByUserId(userid);

		for (Cart cart : carts) {

			Order order = new Order();

			order.setOrderId(UUID.randomUUID().toString());
			order.setOrderDate(LocalDate.now());

			order.setProduct(cart.getProduct());
			order.setPrice(cart.getProduct().getDiscountPrice());

			order.setQuantity(cart.getQuantity());
			order.setUser(cart.getUser());

			order.setStatus(OrderStatus.IN_PROGRESS.getName());
			order.setPaymentType(orderRequest.getPaymentType());

			OrderAddress address = new OrderAddress();
			address.setFirstName(orderRequest.getFirstName());
			address.setLastName(orderRequest.getLastName());
			address.setEmail(orderRequest.getEmail());
			address.setMobileNo(orderRequest.getMobileNo());
			address.setAddress(orderRequest.getAddress());
			address.setCity(orderRequest.getCity());
			address.setState(orderRequest.getState());
			address.setPincode(orderRequest.getPincode());

			order.setOrderAddress(address);

			Order saveOrder = orderRepository.save(order);
			commonUtil.sendMailForOrder(saveOrder, "success");
		}
	}

	@Override
	public List<Order> getOrdersByUser(Integer userId) {
		List<Order> orders = orderRepository.findByUserId(userId);
		return orders;
	}

	@Override
	public Order updateOrderStatus(Integer id, String status) {
		Optional<Order> findById = orderRepository.findById(id);
		if (findById.isPresent()) {
			Order Order = findById.get();
			Order.setStatus(status);
			Order updateOrder = orderRepository.save(Order);
			return updateOrder;
		}
		return null;
	}

	@Override
	public List<Order> getAllOrders() {
		return orderRepository.findAll();
	}

	@Override
	public Page<Order> getAllOrdersPagination(Integer pageNo, Integer pageSize) {
		Pageable pageable = PageRequest.of(pageNo, pageSize);
		return orderRepository.findAll(pageable);

	}

	@Override
	public Order getOrdersByOrderId(String orderId) {
		return orderRepository.findByOrderId(orderId);
	}

}
