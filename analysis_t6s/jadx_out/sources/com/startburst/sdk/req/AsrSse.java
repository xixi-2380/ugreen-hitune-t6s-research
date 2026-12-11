package com.startburst.sdk.req;

import D0.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class AsrSse {
    private int code;
    private boolean complete;
    private String contextId;
    private String failReason;
    private int inputToken;
    private String llmResponse;
    private String msg;
    private int outputToken;
    private String requestId;

    public int getCode() {
        return this.code;
    }

    public String getContextId() {
        return this.contextId;
    }

    public String getFailReason() {
        return this.failReason;
    }

    public int getInputToken() {
        return this.inputToken;
    }

    public String getLlmResponse() {
        return this.llmResponse;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getOutputToken() {
        return this.outputToken;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public boolean isComplete() {
        return this.complete;
    }

    public void setCode(int i3) {
        this.code = i3;
    }

    public void setComplete(boolean z10) {
        this.complete = z10;
    }

    public void setContextId(String str) {
        this.contextId = str;
    }

    public void setFailReason(String str) {
        this.failReason = str;
    }

    public void setInputToken(int i3) {
        this.inputToken = i3;
    }

    public void setLlmResponse(String str) {
        this.llmResponse = str;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setOutputToken(int i3) {
        this.outputToken = i3;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AsrSse{code=");
        sb2.append(this.code);
        sb2.append(", msg='");
        sb2.append(this.msg);
        sb2.append("', failReason='");
        sb2.append(this.failReason);
        sb2.append("', requestId='");
        sb2.append(this.requestId);
        sb2.append("', llmResponse='");
        sb2.append(this.llmResponse);
        sb2.append("', complete=");
        sb2.append(this.complete);
        sb2.append(", contextId='");
        sb2.append(this.contextId);
        sb2.append("', inputToken=");
        sb2.append(this.inputToken);
        sb2.append(", outputToken=");
        return c.m(sb2, this.outputToken, '}');
    }
}
