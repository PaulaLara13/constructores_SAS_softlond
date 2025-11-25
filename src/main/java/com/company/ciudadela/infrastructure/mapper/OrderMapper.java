package com.company.ciudadela.infrastructure.mapper;

import com.company.ciudadela.domain.OrderStatus;
import com.company.ciudadela.domain.model.Order;
import com.company.ciudadela.domain.reactive.ConstructionOrderRow;

public final class OrderMapper {
    private OrderMapper() {}

    public static Order toDomain(ConstructionOrderRow row) {
        if (row == null) return null;
        var o = new Order();
        o.setId(row.getId());
        o.setType(row.getType());
        o.setCoordX(row.getCoordX());
        o.setCoordY(row.getCoordY());
        o.setStatus(row.getStatus() == null ? null : OrderStatus.valueOf(row.getStatus()));
        o.setRequestedDate(row.getRequestedDate());
        o.setStartDate(row.getStartDate());
        o.setEndDate(row.getEndDate());
        return o;
    }

    public static ConstructionOrderRow toRow(Order order) {
        if (order == null) return null;
        var r = new ConstructionOrderRow();
        r.setId(order.getId());
        r.setType(order.getType());
        r.setCoordX(order.getCoordX());
        r.setCoordY(order.getCoordY());
        r.setStatus(order.getStatus() == null ? null : order.getStatus().name());
        r.setRequestedDate(order.getRequestedDate());
        r.setStartDate(order.getStartDate());
        r.setEndDate(order.getEndDate());
        return r;
    }
}
