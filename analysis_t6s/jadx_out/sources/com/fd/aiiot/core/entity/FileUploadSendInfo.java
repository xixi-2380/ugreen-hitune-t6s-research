package com.fd.aiiot.core.entity;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class FileUploadSendInfo {
    private long bSize;
    private boolean isComplete;
    private long offset;
    private String uploadId;

    public long getOffset() {
        return this.offset;
    }

    public String getUploadId() {
        return this.uploadId;
    }

    public long getbSize() {
        return this.bSize;
    }

    public boolean isComplete() {
        return this.isComplete;
    }

    public void setComplete(boolean z10) {
        this.isComplete = z10;
    }

    public void setOffset(long j) {
        this.offset = j;
    }

    public void setUploadId(String str) {
        this.uploadId = str;
    }

    public void setbSize(long j) {
        this.bSize = j;
    }
}
