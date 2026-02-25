package com.example.listycity;

import java.io.Serializable;

// 1. Add "implements Serializable"

public class City implements Serializable {
    private String name;
    private String province;
    public City(){

    }
    public City(String name, String province) {
        this.name = name;
        this.province = province;
    }

    public String getName() {
        return name;
    }

    // 2. Add Setters (as per Hint 1)
    public void setName(String name) {
        this.name = name;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }
}