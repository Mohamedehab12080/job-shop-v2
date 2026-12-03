package com.jobshop.lib.sql.db.adapter.model.interfaces;

public interface OrderAttributes {
    String attributeName();

    Boolean isLocalized();

    String name();

    default Boolean requireJoin(){return false;}
    default String attributeKey(){return null;}
}
