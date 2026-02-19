package com.bharath.order.bo;

import com.bharath.order.bo.exception.BOException;
import com.bharath.order.dao.OrderDAO;
import com.bharath.order.dto.Order;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderBOImplTest {

    public static final int ONE = 1;
    public static final int ZERO = 0;
    public static final int ORDERID = 123;
    private OrderBOImpl bo;
    @Mock
    private OrderDAO doa;

    @BeforeEach
    public void setup(){
        MockitoAnnotations.openMocks(this);
        bo = new OrderBOImpl();
        bo.setDao(doa);
    }
    @Test
    public void placeOrderShouldCreateAnOrder() throws SQLException, BOException {
        Order order = new Order();
//        when(doa.create(order)).thenReturn(1);  //dao.create() will be called
        when(doa.create(any(Order.class))).thenReturn(1);  //dao.create() will be called
        boolean result = bo.placeOrder(order);
        Assertions.assertTrue(result);
        verify(doa,times(1)).create(order); //max no of times method will run
        verify(doa,atLeast(1)).create(order);
    }
    @Test
    public void placeOrderShouldNotCreateAnOrder() throws SQLException, BOException {
        Order order = new Order();
        when(doa.create(order)).thenReturn(ZERO);
        boolean result = bo.placeOrder(order);
        Assertions.assertFalse(result);
        verify(doa).create(order);
    }

    @Test
    public void placeOrderShouldThrowBOException() throws SQLException, BOException {
        Order order = new Order();
        when(doa.create(order)).thenThrow(SQLException.class);
        Assertions.assertThrows(BOException.class, ()->{
            bo.placeOrder(order);
        } );
    }
    @Test
    public void cancelOrderShouldCancelOrder() throws SQLException, BOException {
        Order order = new Order();
        when(doa.read(ORDERID)).thenReturn(order);
        when(doa.update(order)).thenReturn(ONE);


        boolean result = bo.cancelOrder(ORDERID);
        assertTrue(result);

        verify(doa).read(ORDERID);
        verify(doa).update(order);

    }

    @Test
    public void cancelOrderShouldNotCancelOrder() throws SQLException, BOException {
        Order order = new Order();
        when(doa.read(ORDERID)).thenReturn(order);
        when(doa.update(order)).thenReturn(ZERO);


        boolean result = bo.cancelOrder(ORDERID);
        assertFalse(result);

        verify(doa).read(ORDERID);
        verify(doa).update(order);

    }

    @Test
    public void cancelOrderShouldThrowBOExceptionRead() throws SQLException, BOException {

        when(doa.read(anyInt())).thenThrow(SQLException.class);
        Assertions.assertThrows(BOException.class, ()->{
            bo.cancelOrder(ORDERID);
        });
    }

    @Test
    public void cancelOrderShouldThrowBOExceptionOnUpdate() throws SQLException, BOException {

        Order order = new Order();
        when(doa.read(ORDERID)).thenReturn(order);
        when(doa.update(order)).thenThrow(SQLException.class);

        Assertions.assertThrows(BOException.class, ()->{
            bo.cancelOrder(ORDERID);
        });

    }
    @Test
    public void deleteOrder_Deletes_the_Order() throws SQLException, BOException {
        when(doa.delete(ORDERID)).thenReturn(1);
        boolean result = bo.deleteOrder(ORDERID);
        assertTrue(result);
        verify(doa).delete(ORDERID);
    }



}

// stubbing using when
//when allows us to stub the method calls
