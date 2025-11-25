package com.company.ciudadela.domain.model;

import com.company.ciudadela.domain.OrderStatus;
import java.time.LocalDate;

public class Order {
    private Long id;
    private String type;
    private Integer coordX;
    private Integer coordY;
    private OrderStatus status;
    private LocalDate requestedDate;
    private LocalDate startDate;
    private LocalDate endDate;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Integer getCoordX() { return coordX; }
    public void setCoordX(Integer coordX) { this.coordX = coordX; }
    public Integer getCoordY() { return coordY; }
    public void setCoordY(Integer coordY) { this.coordY = coordY; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public LocalDate getRequestedDate() { return requestedDate; }
    public void setRequestedDate(LocalDate requestedDate) { this.requestedDate = requestedDate; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
}
