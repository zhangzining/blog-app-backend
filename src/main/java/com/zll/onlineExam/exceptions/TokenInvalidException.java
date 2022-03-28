package com.zll.onlineExam.exceptions;

import com.zll.onlineExam.enums.MsgCode;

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
