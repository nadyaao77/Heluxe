package com.example.heluxe.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "treatment_id", nullable = false)
    private Treatment treatment;

    @Column(nullable = false)
    private String customerName;

    @Column(nullable = false)
    private String customerEmail;

    @Column(nullable = false)
    private String customerPhone;

    @Column(nullable = false)
    private LocalDateTime startTime;

    @Column(nullable = false)
    private LocalDateTime endTime;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal priceAtBooking;

    @Column(nullable = false)
    private Integer durationAtBooking;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status;

    @Column(unique = true)
    private UUID cancellationToken;

    // Constructor
    public Booking() {
    }

    // Getters

    public Long getId() {
        return id;
    }

    public Treatment getTreatment() {
        return treatment;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public BigDecimal getPriceAtBooking() {
        return priceAtBooking;
    }

    public Integer getDurationAtBooking() {
        return durationAtBooking;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public UUID getCancellationToken() {
        return cancellationToken;
    }

    // Setters

    public void setTreatment(Treatment treatment) {
        this.treatment = treatment;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public void setPriceAtBooking(BigDecimal priceAtBooking) {
        this.priceAtBooking = priceAtBooking;
    }

    public void setDurationAtBooking(Integer durationAtBooking) {
        this.durationAtBooking = durationAtBooking;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public void setCancellationToken(UUID cancellationToken) {
        this.cancellationToken = cancellationToken;
    }
}