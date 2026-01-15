package com.okcl.rainbowbibackend.model.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.util.Map;

/**
 * ai回复结果
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GenResult implements Serializable {
    @Serial
    private static final long serialVersionUID = -88044549406784902L;
    private Long chartId;
    private Map<String, Object> option;
    private String result;
}
