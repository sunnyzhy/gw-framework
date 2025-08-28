package com.zy.vo;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author zhy
 * @date 2025/6/19 18:01
 */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResponseVO<T> implements Serializable {
    @Serial
    private static final long serialVersionUID = -4101535869423928138L;
    Integer code;
    String msg;
    T data;
}
