package com.zyw.zhuangdian.exceptions;

import com.zyw.zhuangdian.enums.MsgCode;

public class TokenInvalidException extends RuntimeException{
    private MsgCode msg;

    public TokenInvalidException(MsgCode msg) {
        this.msg = msg;
    }

    public MsgCode getMsg() {
        return msg;
    }

    public TokenInvalidException() {
    }
}
