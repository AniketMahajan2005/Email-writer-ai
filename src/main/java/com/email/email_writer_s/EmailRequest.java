package com.email.email_writer_s;

import lombok.Data;

@Data

public class EmailRequest {
    private String emailContent;
    private String tone;
}
