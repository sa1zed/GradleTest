package org.example;

public class Order {
    private Long id;
    private String customer;
    private int amount;
    private boolean paid;

    public Order(Long id, String customer, int amount, boolean paid) {
        this.id = id;
        this.customer = customer;
        this.amount = amount;
        this.paid = paid;
    }

    public Long getId() {
        return id;
    }

    public String getCustomer() {
        return customer;
    }

    public int getAmount() {
        return amount;
    }

    public boolean isPaid() {
        return paid;
    }
}
