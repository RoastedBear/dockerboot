package com.bs.boot.boottest.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString
@AllArgsConstructor
public class AppSecurity {
    private String token;
    private List<String> role;
}
