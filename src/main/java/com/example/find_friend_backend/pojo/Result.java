package com.example.find_friend_backend.pojo;

import com.example.find_friend_backend.common.ErrorCode;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Result<T> {
    private Integer code;
    private String message;
    private String description;
    private T data;

    /**
     * 成功返回
     * @param data 成功返回的数据
     * @param <T>
     * @return
     */
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "success", "", data);
    }

    /**
     * 失败返回传入errorcode
     * @param errorCode 失败返回的错误码
     * @return
     */
    public static <T> Result<T> error(ErrorCode errorCode) {
        return new Result<>(errorCode.getCode(), errorCode.getMessage(), errorCode.getDescription(), null);
    }

}
