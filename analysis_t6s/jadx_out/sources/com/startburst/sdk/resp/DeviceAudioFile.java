package com.startburst.sdk.resp;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class DeviceAudioFile {
    private int fileChannel;
    private byte[] fileId;
    private String fileName;
    private int fileSize;
    private int fileType;

    public DeviceAudioFile(String str, int i3) {
        this.fileName = str;
        this.fileSize = i3;
    }

    public int getFileChannel() {
        return this.fileChannel;
    }

    public byte[] getFileId() {
        return this.fileId;
    }

    public String getFileName() {
        return this.fileName;
    }

    public int getFileSize() {
        return this.fileSize;
    }

    public int getFileType() {
        return this.fileType;
    }

    public void setFileChannel(int i3) {
        this.fileChannel = i3;
    }

    public void setFileId(byte[] bArr) {
        this.fileId = bArr;
    }

    public void setFileName(String str) {
        this.fileName = str;
    }

    public void setFileSize(int i3) {
        this.fileSize = i3;
    }

    public void setFileType(int i3) {
        this.fileType = i3;
    }
}
