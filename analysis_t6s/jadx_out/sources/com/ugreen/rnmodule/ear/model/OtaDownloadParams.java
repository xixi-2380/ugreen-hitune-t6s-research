package com.ugreen.rnmodule.ear.model;

import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/OtaDownloadParams;", "", "downloadUrl", "", "md5", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDownloadUrl", "()Ljava/lang/String;", "getMd5", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OtaDownloadParams {
    private final String downloadUrl;
    private final String md5;

    public OtaDownloadParams(String downloadUrl, String str) {
        h.g(downloadUrl, "downloadUrl");
        this.downloadUrl = downloadUrl;
        this.md5 = str;
    }

    public static /* synthetic */ OtaDownloadParams copy$default(OtaDownloadParams otaDownloadParams, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = otaDownloadParams.downloadUrl;
        }
        if ((i3 & 2) != 0) {
            str2 = otaDownloadParams.md5;
        }
        return otaDownloadParams.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMd5() {
        return this.md5;
    }

    public final OtaDownloadParams copy(String downloadUrl, String md5) {
        h.g(downloadUrl, "downloadUrl");
        return new OtaDownloadParams(downloadUrl, md5);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OtaDownloadParams)) {
            return false;
        }
        OtaDownloadParams otaDownloadParams = (OtaDownloadParams) other;
        return h.b(this.downloadUrl, otaDownloadParams.downloadUrl) && h.b(this.md5, otaDownloadParams.md5);
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final String getMd5() {
        return this.md5;
    }

    public int hashCode() {
        int iHashCode = this.downloadUrl.hashCode() * 31;
        String str = this.md5;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return d.i("OtaDownloadParams(downloadUrl=", this.downloadUrl, ", md5=", this.md5, ")");
    }

    public /* synthetic */ OtaDownloadParams(String str, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : str2);
    }
}
