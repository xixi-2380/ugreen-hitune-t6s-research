package com.ugreen.care.domain.model.file;

import D0.c;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0010\u0010\u0015\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018JR\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0010J\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0012J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b%\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b&\u0010\u0010R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010\u0016R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b*\u0010\u0018¨\u0006+"}, d2 = {"Lcom/ugreen/care/domain/model/file/FileUploadPartInfo;", "", "", RequestParameters.UPLOAD_ID, "", RequestParameters.PART_NUMBER, "uploadUrl", "method", "", "uploadExpireSeconds", "", "Lcom/ugreen/care/domain/model/file/FileUploadHeader;", "headerList", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JLjava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "component5", "()J", "component6", "()Ljava/util/List;", "copy", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JLjava/util/List;)Lcom/ugreen/care/domain/model/file/FileUploadPartInfo;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUploadId", "I", "getPartNumber", "getUploadUrl", "getMethod", "J", "getUploadExpireSeconds", "Ljava/util/List;", "getHeaderList", "domain_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FileUploadPartInfo {
    private final List<FileUploadHeader> headerList;
    private final String method;
    private final int partNumber;
    private final long uploadExpireSeconds;
    private final String uploadId;
    private final String uploadUrl;

    public FileUploadPartInfo() {
        this(null, 0, null, null, 0L, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FileUploadPartInfo copy$default(FileUploadPartInfo fileUploadPartInfo, String str, int i3, String str2, String str3, long j, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = fileUploadPartInfo.uploadId;
        }
        if ((i10 & 2) != 0) {
            i3 = fileUploadPartInfo.partNumber;
        }
        if ((i10 & 4) != 0) {
            str2 = fileUploadPartInfo.uploadUrl;
        }
        if ((i10 & 8) != 0) {
            str3 = fileUploadPartInfo.method;
        }
        if ((i10 & 16) != 0) {
            j = fileUploadPartInfo.uploadExpireSeconds;
        }
        if ((i10 & 32) != 0) {
            list = fileUploadPartInfo.headerList;
        }
        List list2 = list;
        long j2 = j;
        return fileUploadPartInfo.copy(str, i3, str2, str3, j2, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUploadId() {
        return this.uploadId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPartNumber() {
        return this.partNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUploadUrl() {
        return this.uploadUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getUploadExpireSeconds() {
        return this.uploadExpireSeconds;
    }

    public final List<FileUploadHeader> component6() {
        return this.headerList;
    }

    public final FileUploadPartInfo copy(String uploadId, int partNumber, String uploadUrl, String method, long uploadExpireSeconds, List<FileUploadHeader> headerList) {
        h.g(uploadId, "uploadId");
        h.g(uploadUrl, "uploadUrl");
        h.g(method, "method");
        h.g(headerList, "headerList");
        return new FileUploadPartInfo(uploadId, partNumber, uploadUrl, method, uploadExpireSeconds, headerList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FileUploadPartInfo)) {
            return false;
        }
        FileUploadPartInfo fileUploadPartInfo = (FileUploadPartInfo) other;
        return h.b(this.uploadId, fileUploadPartInfo.uploadId) && this.partNumber == fileUploadPartInfo.partNumber && h.b(this.uploadUrl, fileUploadPartInfo.uploadUrl) && h.b(this.method, fileUploadPartInfo.method) && this.uploadExpireSeconds == fileUploadPartInfo.uploadExpireSeconds && h.b(this.headerList, fileUploadPartInfo.headerList);
    }

    public final List<FileUploadHeader> getHeaderList() {
        return this.headerList;
    }

    public final String getMethod() {
        return this.method;
    }

    public final int getPartNumber() {
        return this.partNumber;
    }

    public final long getUploadExpireSeconds() {
        return this.uploadExpireSeconds;
    }

    public final String getUploadId() {
        return this.uploadId;
    }

    public final String getUploadUrl() {
        return this.uploadUrl;
    }

    public int hashCode() {
        return this.headerList.hashCode() + d1.d(o.d(o.d(o.c(this.partNumber, this.uploadId.hashCode() * 31, 31), 31, this.uploadUrl), 31, this.method), 31, this.uploadExpireSeconds);
    }

    public String toString() {
        String str = this.uploadId;
        int i3 = this.partNumber;
        String str2 = this.uploadUrl;
        String str3 = this.method;
        long j = this.uploadExpireSeconds;
        List<FileUploadHeader> list = this.headerList;
        StringBuilder sbQ = c.q("FileUploadPartInfo(uploadId=", i3, str, ", partNumber=", ", uploadUrl=");
        c.C(sbQ, str2, ", method=", str3, ", uploadExpireSeconds=");
        sbQ.append(j);
        sbQ.append(", headerList=");
        sbQ.append(list);
        sbQ.append(")");
        return sbQ.toString();
    }

    public FileUploadPartInfo(String uploadId, int i3, String uploadUrl, String method, long j, List<FileUploadHeader> headerList) {
        h.g(uploadId, "uploadId");
        h.g(uploadUrl, "uploadUrl");
        h.g(method, "method");
        h.g(headerList, "headerList");
        this.uploadId = uploadId;
        this.partNumber = i3;
        this.uploadUrl = uploadUrl;
        this.method = method;
        this.uploadExpireSeconds = j;
        this.headerList = headerList;
    }

    public FileUploadPartInfo(String str, int i3, String str2, String str3, long j, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? 0 : i3, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? 0L : j, (i10 & 32) != 0 ? EmptyList.INSTANCE : list);
    }
}
