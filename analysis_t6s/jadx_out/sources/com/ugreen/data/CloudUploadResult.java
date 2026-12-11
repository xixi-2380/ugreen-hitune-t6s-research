package com.ugreen.data;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/ugreen/data/CloudUploadResult;", "", "isSuccessful", "", TmpConstant.PAYLOAD_CODE, "", "eTag", "", "<init>", "(ZILjava/lang/String;)V", "()Z", "getCode", "()I", "getETag", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CloudUploadResult {
    private final int code;
    private final String eTag;
    private final boolean isSuccessful;

    public CloudUploadResult(boolean z10, int i3, String eTag) {
        h.g(eTag, "eTag");
        this.isSuccessful = z10;
        this.code = i3;
        this.eTag = eTag;
    }

    public static /* synthetic */ CloudUploadResult copy$default(CloudUploadResult cloudUploadResult, boolean z10, int i3, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = cloudUploadResult.isSuccessful;
        }
        if ((i10 & 2) != 0) {
            i3 = cloudUploadResult.code;
        }
        if ((i10 & 4) != 0) {
            str = cloudUploadResult.eTag;
        }
        return cloudUploadResult.copy(z10, i3, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsSuccessful() {
        return this.isSuccessful;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getETag() {
        return this.eTag;
    }

    public final CloudUploadResult copy(boolean isSuccessful, int code, String eTag) {
        h.g(eTag, "eTag");
        return new CloudUploadResult(isSuccessful, code, eTag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudUploadResult)) {
            return false;
        }
        CloudUploadResult cloudUploadResult = (CloudUploadResult) other;
        return this.isSuccessful == cloudUploadResult.isSuccessful && this.code == cloudUploadResult.code && h.b(this.eTag, cloudUploadResult.eTag);
    }

    public final int getCode() {
        return this.code;
    }

    public final String getETag() {
        return this.eTag;
    }

    public int hashCode() {
        return this.eTag.hashCode() + o.c(this.code, Boolean.hashCode(this.isSuccessful) * 31, 31);
    }

    public final boolean isSuccessful() {
        return this.isSuccessful;
    }

    public String toString() {
        boolean z10 = this.isSuccessful;
        int i3 = this.code;
        String str = this.eTag;
        StringBuilder sb2 = new StringBuilder("CloudUploadResult(isSuccessful=");
        sb2.append(z10);
        sb2.append(", code=");
        sb2.append(i3);
        sb2.append(", eTag=");
        return d1.p(str, ")", sb2);
    }
}
