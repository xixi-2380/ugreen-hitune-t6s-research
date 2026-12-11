package com.startburst.sdk.core.model;

import D0.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class TtsSampleRate {
    private int code;
    private boolean conversationFinish;
    private int conversationIndex;
    private boolean definite;
    private int dialogId;
    private String failReason;
    private String msg;
    private int playAudioSampleRate;
    private String requestId;
    private int sequence;

    public int getCode() {
        return this.code;
    }

    public int getConversationIndex() {
        return this.conversationIndex;
    }

    public int getDialogId() {
        return this.dialogId;
    }

    public String getFailReason() {
        return this.failReason;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getPlayAudioSampleRate() {
        return this.playAudioSampleRate;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public int getSequence() {
        return this.sequence;
    }

    public boolean isConversationFinish() {
        return this.conversationFinish;
    }

    public boolean isDefinite() {
        return this.definite;
    }

    public void setCode(int i3) {
        this.code = i3;
    }

    public void setConversationFinish(boolean z10) {
        this.conversationFinish = z10;
    }

    public void setConversationIndex(int i3) {
        this.conversationIndex = i3;
    }

    public void setDefinite(boolean z10) {
        this.definite = z10;
    }

    public void setDialogId(int i3) {
        this.dialogId = i3;
    }

    public void setFailReason(String str) {
        this.failReason = str;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setPlayAudioSampleRate(int i3) {
        this.playAudioSampleRate = i3;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }

    public void setSequence(int i3) {
        this.sequence = i3;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ApiResponse{code=");
        sb2.append(this.code);
        sb2.append(", msg='");
        sb2.append(this.msg);
        sb2.append("', failReason='");
        sb2.append(this.failReason);
        sb2.append("', requestId='");
        sb2.append(this.requestId);
        sb2.append("', dialogId=");
        sb2.append(this.dialogId);
        sb2.append(", sequence=");
        sb2.append(this.sequence);
        sb2.append(", definite=");
        sb2.append(this.definite);
        sb2.append(", conversationIndex=");
        sb2.append(this.conversationIndex);
        sb2.append(", conversationFinish=");
        sb2.append(this.conversationFinish);
        sb2.append(", playAudioSampleRate=");
        return c.m(sb2, this.playAudioSampleRate, '}');
    }
}
