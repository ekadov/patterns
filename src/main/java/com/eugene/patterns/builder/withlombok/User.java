package com.eugene.patterns.builder.withlombok;

import lombok.Builder;
import lombok.ToString;

@Builder
@ToString
public class User {
    private String firstName;
    private String lastName;
    private String middleName;
    private String age;
    private String job;
}
