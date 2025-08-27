package com.eugene.patterns.singleton.withenum;

import lombok.Getter;

public enum Singleton {
    INSTANCE;

    @Getter
    private final String baseUrl = "https://some.com";
}
