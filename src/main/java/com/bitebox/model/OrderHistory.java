package com.bitebox.model;

public class OrderHistory {
    private int historyId;
    private int orderId;
    private int userId;

    // Default constructor
    public OrderHistory() {}

    // Parameterized constructor
    public OrderHistory(int historyId, int orderId, int userId) {
        this.historyId = historyId;
        this.orderId = orderId;
        this.userId = userId;
    }

    // Getters and Setters
    public int getHistoryId() {
        return historyId;
    }

    public void setHistoryId(int historyId) {
        this.historyId = historyId;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    @Override
    public String toString() {
        return "OrderHistory [historyId=" + historyId + ", orderId=" + orderId + ", userId=" + userId + "]";
    }
}
