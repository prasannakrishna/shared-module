package com.bhagwat.scm.orderdto;

public enum OrderStatus {
    // Community Domain Statuses
    C_ORDER_CREATED("CRT", "Created", DOMAIN.COMMUNITY),
    C_ORDER_PLANNED("PLN", "Planned", DOMAIN.COMMUNITY),
    C_ORDER_ALLOCATED("ALC", "Allocated", DOMAIN.COMMUNITY),
    C_ORDER_PICKED_UP("PKU", "Picked Up", DOMAIN.COMMUNITY),
    C_ORDER_IN_TRANSIT("INT", "In-transit", DOMAIN.COMMUNITY),
    C_ORDER_DISPATCHED("DSP", "Dispatched", DOMAIN.COMMUNITY),
    C_ORDER_DELIVERED("DLV", "Delivered", DOMAIN.COMMUNITY),

    // Store Domain Statuses
    S_ORDER_RELEASED("REL", "Released", DOMAIN.STORE),
    S_ORDER_ALLOCATED("ALC", "Allocated", DOMAIN.STORE),
    S_ORDER_PICKED("PKD", "Picked", DOMAIN.STORE),
    S_ORDER_SHIPPED("SHP", "Shipped", DOMAIN.STORE),
    S_ORDER_DELIVERED("DLV", "Delivered", DOMAIN.STORE),
    S_ORDER_REPLENISHMENT("RPL", "Delivered", DOMAIN.STORE),

    // Site Domain Statuses
    ST_ORDER_CREATED("CRT", "Created", DOMAIN.SITE),
    ST_ORDER_RELEASED("REL", "Released", DOMAIN.SITE),
    ST_ORDER_HOLD("HLD", "Hold", DOMAIN.SITE),
    ST_ORDER_ALLOCATED("ALC", "Allocated", DOMAIN.SITE),
    ST_ORDER_PICKED("PKD", "Picked", DOMAIN.SITE),
    ST_ORDER_PACKED("PCK", "Packed", DOMAIN.SITE),
    ST_ORDER_REPACK("RPK", "Repack", DOMAIN.SITE),
    ST_ORDER_REPACKED("RPKD", "Repacked", DOMAIN.SITE),
    ST_ORDER_SHIPPED("SHP", "Shipped", DOMAIN.SITE),
    ST_ORDER_IN_TRANSIT("INT", "In-transit", DOMAIN.SITE),
    ST_ORDER_DELIVERED("DLV", "Delivered", DOMAIN.SITE),

    // Seller Domain Statuses
    SL_ORDER_RELEASED("REL", "Released", DOMAIN.SELLER),
    SL_ORDER_PLANNED("PLN", "Planned", DOMAIN.SELLER),
    SL_ORDER_HOLD("HLD", "Hold", DOMAIN.SELLER),
    SL_ORDER_ALLOCATED("ALC", "Allocated", DOMAIN.SELLER),
    SL_ORDER_SHIPPED("SHP", "Shipped", DOMAIN.SELLER);

    private final String code;
    private final String description;
    private final DOMAIN type;

    OrderStatus(String code, String description, DOMAIN type) {
        this.code = code;
        this.description = description;
        this.type = type;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public DOMAIN getType() {
        return type;
    }

    public enum DOMAIN {
        COMMUNITY,
        STORE,
        SITE,
        SELLER,
        CARRIER,
        DELIVERY,
        HUB
    }
}

