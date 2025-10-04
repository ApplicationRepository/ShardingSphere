package com.api.entity;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
public class ProducerEntity implements Serializable {
    private String uuid;
    private String message;
}
