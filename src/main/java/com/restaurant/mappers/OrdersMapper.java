package com.restaurant.mappers;

import com.restaurant.entity.po.Orders;
import org.apache.ibatis.annotations.*;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;


@Mapper
public interface OrdersMapper{

	Orders selectByOrderId(@Param("orderId")String orderId);

    Integer getTodayMaxSerialNumber(LocalDateTime start, LocalDateTime end);

	List<Orders> findByTimeRange(Date start, Date end);

	@Update("UPDATE orders SET status = #{status} WHERE order_id = #{orderId}")
	void updateStatus(@Param("orderId") String orderId,
						 @Param("status") Integer status);

	@Insert("INSERT INTO orders(order_id, serial_number, table_number, order_time, total_amount, status) " +
			"VALUES(#{orderId}, #{serialNumber}, #{tableNumber}, #{orderTime}, #{totalAmount}, #{status})")
	void insert(Orders order);

	Integer findCountByTimeRange(Date start, Date end);

	List<Orders> findByTimeRangePage(Date start, Date end, Integer offset, Integer pageSize);
}