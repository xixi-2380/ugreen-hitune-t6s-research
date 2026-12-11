package com.ugreen.rnmodule.ear.model;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0011J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010\u0011¨\u0006!"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/NativeDownloadEventData;", "", "", "requestId", "", "contentLength", "bytesWritten", "", "status", "<init>", "(Ljava/lang/String;JJI)V", "component1", "()Ljava/lang/String;", "component2", "()J", "component3", "component4", "()I", "copy", "(Ljava/lang/String;JJI)Lcom/ugreen/rnmodule/ear/model/NativeDownloadEventData;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getRequestId", "J", "getContentLength", "getBytesWritten", "I", "getStatus", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NativeDownloadEventData {
    private final long bytesWritten;
    private final long contentLength;
    private final String requestId;
    private final int status;

    public NativeDownloadEventData(String requestId, long j, long j2, int i3) {
        h.g(requestId, "requestId");
        this.requestId = requestId;
        this.contentLength = j;
        this.bytesWritten = j2;
        this.status = i3;
    }

    public static /* synthetic */ NativeDownloadEventData copy$default(NativeDownloadEventData nativeDownloadEventData, String str, long j, long j2, int i3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = nativeDownloadEventData.requestId;
        }
        if ((i10 & 2) != 0) {
            j = nativeDownloadEventData.contentLength;
        }
        if ((i10 & 4) != 0) {
            j2 = nativeDownloadEventData.bytesWritten;
        }
        if ((i10 & 8) != 0) {
            i3 = nativeDownloadEventData.status;
        }
        int i11 = i3;
        return nativeDownloadEventData.copy(str, j, j2, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getContentLength() {
        return this.contentLength;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getBytesWritten() {
        return this.bytesWritten;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    public final NativeDownloadEventData copy(String requestId, long contentLength, long bytesWritten, int status) {
        h.g(requestId, "requestId");
        return new NativeDownloadEventData(requestId, contentLength, bytesWritten, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NativeDownloadEventData)) {
            return false;
        }
        NativeDownloadEventData nativeDownloadEventData = (NativeDownloadEventData) other;
        return h.b(this.requestId, nativeDownloadEventData.requestId) && this.contentLength == nativeDownloadEventData.contentLength && this.bytesWritten == nativeDownloadEventData.bytesWritten && this.status == nativeDownloadEventData.status;
    }

    public final long getBytesWritten() {
        return this.bytesWritten;
    }

    public final long getContentLength() {
        return this.contentLength;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        return Integer.hashCode(this.status) + d1.d(d1.d(this.requestId.hashCode() * 31, 31, this.contentLength), 31, this.bytesWritten);
    }

    public String toString() {
        String str = this.requestId;
        long j = this.contentLength;
        long j2 = this.bytesWritten;
        int i3 = this.status;
        StringBuilder sb2 = new StringBuilder("NativeDownloadEventData(requestId=");
        sb2.append(str);
        sb2.append(", contentLength=");
        sb2.append(j);
        d1.C(sb2, ", bytesWritten=", j2, ", status=");
        return o.p(sb2, i3, ")");
    }
}
