package com.example.FoodFrenzy.entities;

import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "orders")
public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Use IDENTITY for compatibility with most DBs
    private int oId;

    @Column(nullable = false, length = 100)
    private String oName;

    @Column(nullable = false)
    private double oPrice;

    @Column(nullable = false)
    private int oQuantity;

    @Temporal(TemporalType.TIMESTAMP)
    private Date orderDate;

    @Column(nullable = false)
    private double totalAmount; // Fix typo: totalAmmout -> totalAmount

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_u_id", nullable = false)
    private User user;

    // Getters and setters
    public int getoId() {
        return oId;
    }

    public void setoId(int oId) {
        this.oId = oId;
    }

    public String getoName() {
        return oName;
    }

    public void setoName(String oName) {
        this.oName = oName;
    }

    public double getoPrice() {
        return oPrice;
    }

    public void setoPrice(double oPrice) {
        this.oPrice = oPrice;
    }

    public int getoQuantity() {
        return oQuantity;
    }

    public void setoQuantity(int oQuantity) {
        this.oQuantity = oQuantity;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "Orders [oId=" + oId +
                ", oName=" + oName +
                ", oPrice=" + oPrice +
                ", oQuantity=" + oQuantity +
                ", orderDate=" + orderDate +
                ", totalAmount=" + totalAmount +
                ", user=" + (user != null ? user.getUemail() : null) +
                "]";
    }

    public void setTotalAmmout(double totalAmount) {
    }
}
