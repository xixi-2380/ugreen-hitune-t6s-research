package com.aliyun.alink.linksdk.tools;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AError {
    public static final int AKErrorInvokeNetError = 4101;
    public static final int AKErrorInvokeServerError = 4102;
    public static final int AKErrorLoginTokenIllegalError = 4001;
    public static final int AKErrorServerBusinessError = 4103;
    public static final int AKErrorSuccess = 0;
    public static final int AKErrorUnknownError = 4201;
    public static final String ERR_DOMAIN_NAME_ALINK = "alinkErrorDomain";
    private int code;
    private String domain = "alinkErrorDomain";
    private String msg;
    private Object originResponseObj;
    private int subCode;
    private String subDomain;
    private String subMsg;

    public int getCode() {
        return this.code;
    }

    public String getDomain() {
        return this.domain;
    }

    public String getMsg() {
        return this.msg;
    }

    public Object getOriginResponseObject() {
        return this.originResponseObj;
    }

    public int getSubCode() {
        return this.subCode;
    }

    public String getSubDomain() {
        return this.subDomain;
    }

    public String getSubMsg() {
        return this.subMsg;
    }

    public void setCode(int i3) {
        this.code = i3;
    }

    public void setDomain(String str) {
        this.domain = str;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setOriginResponseObject(Object obj) {
        this.originResponseObj = obj;
    }

    public void setSubCode(int i3) {
        this.subCode = i3;
    }

    public void setSubDomain(String str) {
        this.subDomain = str;
    }

    public void setSubMsg(String str) {
        this.subMsg = str;
    }
}
