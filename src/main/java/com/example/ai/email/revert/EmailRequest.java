package com.example.ai.email.revert;

import lombok.Data;

@Data
public class EmailRequest {
    private String emailContent;
    private String tone;
}
