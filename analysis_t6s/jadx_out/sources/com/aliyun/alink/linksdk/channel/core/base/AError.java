package com.aliyun.alink.linksdk.channel.core.base;

import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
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

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AError{domain='");
        sb2.append(this.domain);
        sb2.append("', code=");
        sb2.append(this.code);
        sb2.append(", msg='");
        sb2.append(this.msg);
        sb2.append("', subDomain='");
        sb2.append(this.subDomain);
        sb2.append("', subCode=");
        sb2.append(this.subCode);
        sb2.append(", subMsg='");
        sb2.append(this.subMsg);
        sb2.append("', originResponseObj=");
        return o.r(sb2, this.originResponseObj, '}');
    }
}
