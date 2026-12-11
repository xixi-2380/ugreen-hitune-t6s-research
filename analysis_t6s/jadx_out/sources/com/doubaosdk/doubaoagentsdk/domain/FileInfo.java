package com.doubaosdk.doubaoagentsdk.domain;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class FileInfo {
    private String fileName;
    private long fileSize;
    private long lastModified;
    private String path;

    public FileInfo(String str, long j, String str2, long j2) {
        this.fileName = str;
        this.fileSize = j;
        this.path = str2;
        this.lastModified = j2;
    }

    public String getFileName() {
        return this.fileName;
    }

    public long getFileSize() {
        return this.fileSize;
    }

    public long getLastModified() {
        return this.lastModified;
    }

    public String getPath() {
        return this.path;
    }

    public void setFileName(String str) {
        this.fileName = str;
    }

    public void setFileSize(long j) {
        this.fileSize = j;
    }

    public void setLastModified(long j) {
        this.lastModified = j;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FileInfo{fileName='");
        sb2.append(this.fileName);
        sb2.append("', path='");
        sb2.append(this.path);
        sb2.append("', fileSize=");
        sb2.append(this.fileSize);
        sb2.append(", lastModified=");
        return d1.s(sb2, this.lastModified, '}');
    }
}
