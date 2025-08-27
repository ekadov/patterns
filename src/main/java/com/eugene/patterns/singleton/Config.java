package com.eugene.patterns.singleton;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class Config {

    private String baseUrl = "https://someUrl.com";
    private String someParameter = "Some parameter";

    public static Config getInstance() {
        return SingletonHolder.INSTANCE;
    }

    private static class SingletonHolder {
        public static final Config INSTANCE = new Config();
    }

}
