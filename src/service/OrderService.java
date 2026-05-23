package service;

import adapter.PaymentProcessor;
import model.Cart;
import observer.OrderObserver;
import strategy.DiscountStrategy;

import java.util.ArrayList;
import java.util.List;

public class OrderService {

    private DiscountStrategy discountStrategy;
    private PaymentProcessor paymentProcessor;

    private List<OrderObserver> observers = new ArrayList<>();

    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public void setPaymentProcessor(PaymentProcessor paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
    }

    public void addObserver(OrderObserver observer) {
        observers.add(observer);
    }

    public void checkout(Cart cart) {
        double originalTotal = cart.calculateTotal();
        System.out.println("\nTotal original: S/ " + originalTotal);
        double finalTotal = originalTotal;

        if (discountStrategy != null) {
            finalTotal = discountStrategy.applyDiscount(originalTotal);
        }
        System.out.println("\nCompra confirmada por S/ " + finalTotal + "\n");
        if (paymentProcessor != null) {
            paymentProcessor.pay(finalTotal);
        }

        System.out.println();
        notifyObservers();
    }

    private void notifyObservers() {
        for (OrderObserver observer : observers) {
            observer.update("Compra realizada");
        }
    }
}