package com.cts.dto;

import lombok.Data;

@Data
public class EmployeeRequestDTO {
    private String name;
    private String email;
    private String department;
}