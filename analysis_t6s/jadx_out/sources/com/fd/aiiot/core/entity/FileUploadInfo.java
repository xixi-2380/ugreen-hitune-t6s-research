package com.fd.aiiot.core.entity;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class FileUploadInfo {
    private String conflictStrategy;
    private ExtraParams extraParams;
    private String ficMode;
    private String ficValue;
    private String fileName;
    private long fileSize;
    private String initUid;

    public String getConflictStrategy() {
        return this.conflictStrategy;
    }

    public ExtraParams getExtraParams() {
        return this.extraParams;
    }

    public String getFicMode() {
        return this.ficMode;
    }

    public String getFicValue() {
        return this.ficValue;
    }

    public String getFileName() {
        return this.fileName;
    }

    public long getFileSize() {
        return this.fileSize;
    }

    public String getInitUid() {
        return this.initUid;
    }

    public void setConflictStrategy(String str) {
        this.conflictStrategy = str;
    }

    public void setExtraParams(ExtraParams extraParams) {
        this.extraParams = extraParams;
    }

    public void setFicMode(String str) {
        this.ficMode = str;
    }

    public void setFicValue(String str) {
        this.ficValue = str;
    }

    public void setFileName(String str) {
        this.fileName = str;
    }

    public void setFileSize(long j) {
        this.fileSize = j;
    }

    public void setInitUid(String str) {
        this.initUid = str;
    }
}
