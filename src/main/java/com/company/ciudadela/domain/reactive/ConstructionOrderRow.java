package com.company.ciudadela.domain.reactive;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDate;

@Table("construction_orders")
public class ConstructionOrderRow {
    @Id
    private Long id;
    private String type;
    @Column("coord_x")
    private Integer coordX;
    @Column("coord_y")
    private Integer coordY;
    private String status;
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
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDate getRequestedDate() { return requestedDate; }
    public void setRequestedDate(LocalDate requestedDate) { this.requestedDate = requestedDate; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
}
