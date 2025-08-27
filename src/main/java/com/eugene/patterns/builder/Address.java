package com.eugene.patterns.builder;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;

@ToString
@Getter
public class Address {
    private final String street;
    private final String district;
    private final String house;
    private final String apartment;
    private final String city;

    public Address(Builder builder) {
        this.street = builder.street;
        this.district = builder.district;
        this.house = builder.house;
        this.apartment = builder.apartment;
        this.city = builder.city;
    }

    @Setter
    @Accessors(chain = true)
    public static class Builder {
        private String street;
        private String district;
        private String house;
        private String apartment;
        private String city;

        public Address build() {
            return new Address(this);
        }
    }
}
