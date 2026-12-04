package com.example.controllers;

import com.example.model.MachineType;

import java.util.List;

public class ViewUtility {

    private static final String ROOT = "http://localhost:8080/SpringMVC";

    private static String prepareTypesUrlPart(List<MachineType> types) {
        StringBuilder base = new StringBuilder();
        for (MachineType type : types) {
            base.append("&type=").append(type);
        }
        return base.toString();
    }

    public static String getNextPageLink(String context, boolean isLast, String name, List<MachineType> types, int page,
                                         int pageSize) {
        if (isLast) return null;
        return ROOT + context + "name=" + name + prepareTypesUrlPart(types) + "&page=" + (page + 1) + "&size=" + pageSize;
    }

    public static String getPrevPageLink(String context, boolean isFirst, String name, List<MachineType> types, int page,
                                         int pageSize) {
        if (isFirst) return null;
        return ROOT + context + "name=" + name + prepareTypesUrlPart(types) + "&page=" + (page - 1) + "&size=" + pageSize;
    }
}
