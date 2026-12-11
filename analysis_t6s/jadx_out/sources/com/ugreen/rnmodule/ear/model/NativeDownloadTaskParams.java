package com.ugreen.rnmodule.ear.model;

import D0.c;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/NativeDownloadTaskParams;", "", "url", "", "appName", "userId", "fileDir", "fileName", "requestId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getAppName", "getUserId", "getFileDir", "getFileName", "getRequestId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NativeDownloadTaskParams {
    private final String appName;
    private final String fileDir;
    private final String fileName;
    private final String requestId;
    private final String url;
    private final String userId;

    public NativeDownloadTaskParams(String url, String appName, String userId, String fileDir, String fileName, String requestId) {
        h.g(url, "url");
        h.g(appName, "appName");
        h.g(userId, "userId");
        h.g(fileDir, "fileDir");
        h.g(fileName, "fileName");
        h.g(requestId, "requestId");
        this.url = url;
        this.appName = appName;
        this.userId = userId;
        this.fileDir = fileDir;
        this.fileName = fileName;
        this.requestId = requestId;
    }

    public static /* synthetic */ NativeDownloadTaskParams copy$default(NativeDownloadTaskParams nativeDownloadTaskParams, String str, String str2, String str3, String str4, String str5, String str6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = nativeDownloadTaskParams.url;
        }
        if ((i3 & 2) != 0) {
            str2 = nativeDownloadTaskParams.appName;
        }
        if ((i3 & 4) != 0) {
            str3 = nativeDownloadTaskParams.userId;
        }
        if ((i3 & 8) != 0) {
            str4 = nativeDownloadTaskParams.fileDir;
        }
        if ((i3 & 16) != 0) {
            str5 = nativeDownloadTaskParams.fileName;
        }
        if ((i3 & 32) != 0) {
            str6 = nativeDownloadTaskParams.requestId;
        }
        String str7 = str5;
        String str8 = str6;
        return nativeDownloadTaskParams.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFileDir() {
        return this.fileDir;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    public final NativeDownloadTaskParams copy(String url, String appName, String userId, String fileDir, String fileName, String requestId) {
        h.g(url, "url");
        h.g(appName, "appName");
        h.g(userId, "userId");
        h.g(fileDir, "fileDir");
        h.g(fileName, "fileName");
        h.g(requestId, "requestId");
        return new NativeDownloadTaskParams(url, appName, userId, fileDir, fileName, requestId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NativeDownloadTaskParams)) {
            return false;
        }
        NativeDownloadTaskParams nativeDownloadTaskParams = (NativeDownloadTaskParams) other;
        return h.b(this.url, nativeDownloadTaskParams.url) && h.b(this.appName, nativeDownloadTaskParams.appName) && h.b(this.userId, nativeDownloadTaskParams.userId) && h.b(this.fileDir, nativeDownloadTaskParams.fileDir) && h.b(this.fileName, nativeDownloadTaskParams.fileName) && h.b(this.requestId, nativeDownloadTaskParams.requestId);
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getFileDir() {
        return this.fileDir;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        return this.requestId.hashCode() + o.d(o.d(o.d(o.d(this.url.hashCode() * 31, 31, this.appName), 31, this.userId), 31, this.fileDir), 31, this.fileName);
    }

    public String toString() {
        String str = this.url;
        String str2 = this.appName;
        String str3 = this.userId;
        String str4 = this.fileDir;
        String str5 = this.fileName;
        String str6 = this.requestId;
        StringBuilder sbO = d.o("NativeDownloadTaskParams(url=", str, ", appName=", str2, ", userId=");
        c.C(sbO, str3, ", fileDir=", str4, ", fileName=");
        return d.k(sbO, str5, ", requestId=", str6, ")");
    }
}
