package com.aliyun.alink.linksdk.tmp.network;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class BaseException extends Exception {
    protected int code;
    protected String errorMessage;

    public BaseException() {
    }

    public int getCode() {
        return this.code;
    }

    public String getErrorMessage() {
        String str = this.errorMessage;
        return str != null ? str : super.getMessage();
    }

    public abstract boolean handle(Context context);

    public void setCode(int i3) {
        this.code = i3;
    }

    public void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public BaseException(String str) {
        super(str);
    }

    public BaseException(Throwable th) {
        super(th);
    }

    public BaseException(int i3, String str) {
        this.code = i3;
        this.errorMessage = str;
    }

    public BaseException(String str, Throwable th) {
        super(th);
        this.errorMessage = str;
    }

    public BaseException(int i3, String str, Throwable th) {
        super(th);
        this.code = i3;
        this.errorMessage = str;
    }
}
