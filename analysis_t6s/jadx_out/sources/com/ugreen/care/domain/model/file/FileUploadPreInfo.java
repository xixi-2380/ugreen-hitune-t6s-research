package com.ugreen.care.domain.model.file;

import D0.c;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015J\u0010\u0010\u001a\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJp\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b!\u0010\u0015J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0013J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b+\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b,\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b-\u0010\u0015R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b.\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010/\u001a\u0004\b0\u0010\u001bR\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\f\u0010/\u001a\u0004\b1\u0010\u001bR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u000f\u00102\u001a\u0004\b3\u0010\u001eR\u0011\u00104\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b4\u00105R\u0011\u00106\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b6\u00105¨\u00067"}, d2 = {"Lcom/ugreen/care/domain/model/file/FileUploadPreInfo;", "", "", "uploadStrategy", "", "fileKey", RequestParameters.UPLOAD_ID, "uploadUrl", "fileAccessAddress", "method", "", "uploadExpireSeconds", "chunkSize", "", "Lcom/ugreen/care/domain/model/file/FileUploadHeader;", "headerList", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/util/List;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "()J", "component8", "component9", "()Ljava/util/List;", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/util/List;)Lcom/ugreen/care/domain/model/file/FileUploadPreInfo;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getUploadStrategy", "Ljava/lang/String;", "getFileKey", "getUploadId", "getUploadUrl", "getFileAccessAddress", "getMethod", "J", "getUploadExpireSeconds", "getChunkSize", "Ljava/util/List;", "getHeaderList", "isSingleUpload", "()Z", "isMultipartUpload", "domain_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FileUploadPreInfo {
    private final long chunkSize;
    private final String fileAccessAddress;
    private final String fileKey;
    private final List<FileUploadHeader> headerList;
    private final String method;
    private final long uploadExpireSeconds;
    private final String uploadId;
    private final int uploadStrategy;
    private final String uploadUrl;

    public FileUploadPreInfo() {
        this(0, null, null, null, null, null, 0L, 0L, null, 511, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FileUploadPreInfo copy$default(FileUploadPreInfo fileUploadPreInfo, int i3, String str, String str2, String str3, String str4, String str5, long j, long j2, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i3 = fileUploadPreInfo.uploadStrategy;
        }
        if ((i10 & 2) != 0) {
            str = fileUploadPreInfo.fileKey;
        }
        if ((i10 & 4) != 0) {
            str2 = fileUploadPreInfo.uploadId;
        }
        if ((i10 & 8) != 0) {
            str3 = fileUploadPreInfo.uploadUrl;
        }
        if ((i10 & 16) != 0) {
            str4 = fileUploadPreInfo.fileAccessAddress;
        }
        if ((i10 & 32) != 0) {
            str5 = fileUploadPreInfo.method;
        }
        if ((i10 & 64) != 0) {
            j = fileUploadPreInfo.uploadExpireSeconds;
        }
        if ((i10 & 128) != 0) {
            j2 = fileUploadPreInfo.chunkSize;
        }
        if ((i10 & 256) != 0) {
            list = fileUploadPreInfo.headerList;
        }
        List list2 = list;
        long j3 = j2;
        long j9 = j;
        String str6 = str4;
        String str7 = str5;
        return fileUploadPreInfo.copy(i3, str, str2, str3, str6, str7, j9, j3, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getUploadStrategy() {
        return this.uploadStrategy;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFileKey() {
        return this.fileKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUploadId() {
        return this.uploadId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUploadUrl() {
        return this.uploadUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFileAccessAddress() {
        return this.fileAccessAddress;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getUploadExpireSeconds() {
        return this.uploadExpireSeconds;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getChunkSize() {
        return this.chunkSize;
    }

    public final List<FileUploadHeader> component9() {
        return this.headerList;
    }

    public final FileUploadPreInfo copy(int uploadStrategy, String fileKey, String uploadId, String uploadUrl, String fileAccessAddress, String method, long uploadExpireSeconds, long chunkSize, List<FileUploadHeader> headerList) {
        h.g(fileKey, "fileKey");
        h.g(uploadId, "uploadId");
        h.g(uploadUrl, "uploadUrl");
        h.g(fileAccessAddress, "fileAccessAddress");
        h.g(method, "method");
        h.g(headerList, "headerList");
        return new FileUploadPreInfo(uploadStrategy, fileKey, uploadId, uploadUrl, fileAccessAddress, method, uploadExpireSeconds, chunkSize, headerList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FileUploadPreInfo)) {
            return false;
        }
        FileUploadPreInfo fileUploadPreInfo = (FileUploadPreInfo) other;
        return this.uploadStrategy == fileUploadPreInfo.uploadStrategy && h.b(this.fileKey, fileUploadPreInfo.fileKey) && h.b(this.uploadId, fileUploadPreInfo.uploadId) && h.b(this.uploadUrl, fileUploadPreInfo.uploadUrl) && h.b(this.fileAccessAddress, fileUploadPreInfo.fileAccessAddress) && h.b(this.method, fileUploadPreInfo.method) && this.uploadExpireSeconds == fileUploadPreInfo.uploadExpireSeconds && this.chunkSize == fileUploadPreInfo.chunkSize && h.b(this.headerList, fileUploadPreInfo.headerList);
    }

    public final long getChunkSize() {
        return this.chunkSize;
    }

    public final String getFileAccessAddress() {
        return this.fileAccessAddress;
    }

    public final String getFileKey() {
        return this.fileKey;
    }

    public final List<FileUploadHeader> getHeaderList() {
        return this.headerList;
    }

    public final String getMethod() {
        return this.method;
    }

    public final long getUploadExpireSeconds() {
        return this.uploadExpireSeconds;
    }

    public final String getUploadId() {
        return this.uploadId;
    }

    public final int getUploadStrategy() {
        return this.uploadStrategy;
    }

    public final String getUploadUrl() {
        return this.uploadUrl;
    }

    public int hashCode() {
        return this.headerList.hashCode() + d1.d(d1.d(o.d(o.d(o.d(o.d(o.d(Integer.hashCode(this.uploadStrategy) * 31, 31, this.fileKey), 31, this.uploadId), 31, this.uploadUrl), 31, this.fileAccessAddress), 31, this.method), 31, this.uploadExpireSeconds), 31, this.chunkSize);
    }

    public final boolean isMultipartUpload() {
        return this.uploadStrategy == 2;
    }

    public final boolean isSingleUpload() {
        return this.uploadStrategy == 1;
    }

    public String toString() {
        int i3 = this.uploadStrategy;
        String str = this.fileKey;
        String str2 = this.uploadId;
        String str3 = this.uploadUrl;
        String str4 = this.fileAccessAddress;
        String str5 = this.method;
        long j = this.uploadExpireSeconds;
        long j2 = this.chunkSize;
        List<FileUploadHeader> list = this.headerList;
        StringBuilder sbN = d.n("FileUploadPreInfo(uploadStrategy=", i3, ", fileKey=", str, ", uploadId=");
        c.C(sbN, str2, ", uploadUrl=", str3, ", fileAccessAddress=");
        c.C(sbN, str4, ", method=", str5, ", uploadExpireSeconds=");
        sbN.append(j);
        d1.C(sbN, ", chunkSize=", j2, ", headerList=");
        sbN.append(list);
        sbN.append(")");
        return sbN.toString();
    }

    public FileUploadPreInfo(int i3, String fileKey, String uploadId, String uploadUrl, String fileAccessAddress, String method, long j, long j2, List<FileUploadHeader> headerList) {
        h.g(fileKey, "fileKey");
        h.g(uploadId, "uploadId");
        h.g(uploadUrl, "uploadUrl");
        h.g(fileAccessAddress, "fileAccessAddress");
        h.g(method, "method");
        h.g(headerList, "headerList");
        this.uploadStrategy = i3;
        this.fileKey = fileKey;
        this.uploadId = uploadId;
        this.uploadUrl = uploadUrl;
        this.fileAccessAddress = fileAccessAddress;
        this.method = method;
        this.uploadExpireSeconds = j;
        this.chunkSize = j2;
        this.headerList = headerList;
    }

    public FileUploadPreInfo(int i3, String str, String str2, String str3, String str4, String str5, long j, long j2, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0 : i3, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? "" : str4, (i10 & 32) != 0 ? "" : str5, (i10 & 64) != 0 ? 0L : j, (i10 & 128) != 0 ? 0L : j2, (i10 & 256) != 0 ? EmptyList.INSTANCE : list);
    }
}
