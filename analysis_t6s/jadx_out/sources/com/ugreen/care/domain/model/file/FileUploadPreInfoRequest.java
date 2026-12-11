package com.ugreen.care.domain.model.file;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0011J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010\u0011¨\u0006!"}, d2 = {"Lcom/ugreen/care/domain/model/file/FileUploadPreInfoRequest;", "", "", "fileName", "", "fileSize", "fileMd5", "", "bizType", "<init>", "(Ljava/lang/String;JLjava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "()J", "component3", "component4", "()I", "copy", "(Ljava/lang/String;JLjava/lang/String;I)Lcom/ugreen/care/domain/model/file/FileUploadPreInfoRequest;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFileName", "J", "getFileSize", "getFileMd5", "I", "getBizType", "domain_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FileUploadPreInfoRequest {
    private final int bizType;
    private final String fileMd5;
    private final String fileName;
    private final long fileSize;

    public FileUploadPreInfoRequest(String fileName, long j, String fileMd5, int i3) {
        h.g(fileName, "fileName");
        h.g(fileMd5, "fileMd5");
        this.fileName = fileName;
        this.fileSize = j;
        this.fileMd5 = fileMd5;
        this.bizType = i3;
    }

    public static /* synthetic */ FileUploadPreInfoRequest copy$default(FileUploadPreInfoRequest fileUploadPreInfoRequest, String str, long j, String str2, int i3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = fileUploadPreInfoRequest.fileName;
        }
        if ((i10 & 2) != 0) {
            j = fileUploadPreInfoRequest.fileSize;
        }
        if ((i10 & 4) != 0) {
            str2 = fileUploadPreInfoRequest.fileMd5;
        }
        if ((i10 & 8) != 0) {
            i3 = fileUploadPreInfoRequest.bizType;
        }
        return fileUploadPreInfoRequest.copy(str, j, str2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getFileSize() {
        return this.fileSize;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFileMd5() {
        return this.fileMd5;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getBizType() {
        return this.bizType;
    }

    public final FileUploadPreInfoRequest copy(String fileName, long fileSize, String fileMd5, int bizType) {
        h.g(fileName, "fileName");
        h.g(fileMd5, "fileMd5");
        return new FileUploadPreInfoRequest(fileName, fileSize, fileMd5, bizType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FileUploadPreInfoRequest)) {
            return false;
        }
        FileUploadPreInfoRequest fileUploadPreInfoRequest = (FileUploadPreInfoRequest) other;
        return h.b(this.fileName, fileUploadPreInfoRequest.fileName) && this.fileSize == fileUploadPreInfoRequest.fileSize && h.b(this.fileMd5, fileUploadPreInfoRequest.fileMd5) && this.bizType == fileUploadPreInfoRequest.bizType;
    }

    public final int getBizType() {
        return this.bizType;
    }

    public final String getFileMd5() {
        return this.fileMd5;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final long getFileSize() {
        return this.fileSize;
    }

    public int hashCode() {
        return Integer.hashCode(this.bizType) + o.d(d1.d(this.fileName.hashCode() * 31, 31, this.fileSize), 31, this.fileMd5);
    }

    public String toString() {
        return "FileUploadPreInfoRequest(fileName=" + this.fileName + ", fileSize=" + this.fileSize + ", fileMd5=" + this.fileMd5 + ", bizType=" + this.bizType + ")";
    }
}
