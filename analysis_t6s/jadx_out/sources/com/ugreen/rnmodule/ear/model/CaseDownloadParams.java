package com.ugreen.rnmodule.ear.model;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/CaseDownloadParams;", "", "downloadUrl", "", "version", "md5", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDownloadUrl", "()Ljava/lang/String;", "getVersion", "getMd5", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CaseDownloadParams {
    private final String downloadUrl;
    private final String md5;
    private final String version;

    public CaseDownloadParams(String downloadUrl, String version, String str) {
        h.g(downloadUrl, "downloadUrl");
        h.g(version, "version");
        this.downloadUrl = downloadUrl;
        this.version = version;
        this.md5 = str;
    }

    public static /* synthetic */ CaseDownloadParams copy$default(CaseDownloadParams caseDownloadParams, String str, String str2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = caseDownloadParams.downloadUrl;
        }
        if ((i3 & 2) != 0) {
            str2 = caseDownloadParams.version;
        }
        if ((i3 & 4) != 0) {
            str3 = caseDownloadParams.md5;
        }
        return caseDownloadParams.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMd5() {
        return this.md5;
    }

    public final CaseDownloadParams copy(String downloadUrl, String version, String md5) {
        h.g(downloadUrl, "downloadUrl");
        h.g(version, "version");
        return new CaseDownloadParams(downloadUrl, version, md5);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CaseDownloadParams)) {
            return false;
        }
        CaseDownloadParams caseDownloadParams = (CaseDownloadParams) other;
        return h.b(this.downloadUrl, caseDownloadParams.downloadUrl) && h.b(this.version, caseDownloadParams.version) && h.b(this.md5, caseDownloadParams.md5);
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iD = o.d(this.downloadUrl.hashCode() * 31, 31, this.version);
        String str = this.md5;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return d1.p(this.md5, ")", d.o("CaseDownloadParams(downloadUrl=", this.downloadUrl, ", version=", this.version, ", md5="));
    }

    public /* synthetic */ CaseDownloadParams(String str, String str2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i3 & 4) != 0 ? null : str3);
    }
}
