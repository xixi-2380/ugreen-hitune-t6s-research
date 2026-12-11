package com.startburst.sdk.resp;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class FileTaskRes {
    private String failReason;
    private int statusCode;
    private String statusMsg;
    private String taskId;
    private String taskType;

    public String getFailReason() {
        return this.failReason;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public String getStatusMsg() {
        return this.statusMsg;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public String getTaskType() {
        return this.taskType;
    }

    public void setFailReason(String str) {
        this.failReason = str;
    }

    public void setStatusCode(int i3) {
        this.statusCode = i3;
    }

    public void setStatusMsg(String str) {
        this.statusMsg = str;
    }

    public void setTaskId(String str) {
        this.taskId = str;
    }

    public void setTaskType(String str) {
        this.taskType = str;
    }
}
